package com.healthadvisor.service;

import com.healthadvisor.plugin.Plugin;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class AiAdvisorService {
    private static final Logger logger = LoggerFactory.getLogger(AiAdvisorService.class);

    private final List<Plugin> plugins;

    public AiAdvisorService(List<Plugin> plugins) {
        this.plugins = plugins;
    }

    @org.springframework.beans.factory.annotation.Value("${GEMINI_API_KEY:}")
    private String apiKey;

    public String chat(String userMessage) {
        logger.info("AI chat request: {}", userMessage);

        if (apiKey == null || apiKey.isEmpty()) {
            String fallbackPrefix = "[Note: No LLM configured and responses will be based on project config and still work]\n\n";
            // 1. Tool Selection (MCP-style)
            String toolName = "advice_database";
            if (userMessage.toLowerCase().contains("prescription") ||
                    userMessage.toLowerCase().contains("medicine") ||
                    userMessage.toLowerCase().contains("mg")) {
                toolName = "prescription_expert";
            }

            final String finalToolName = toolName;
            Plugin selectedPlugin = plugins.stream()
                    .filter(p -> p.getName().equals(finalToolName))
                    .findFirst()
                    .orElse(null);

            if (selectedPlugin != null) {
                Map<String, Object> params = new HashMap<>();
                params.put("query", userMessage);
                return fallbackPrefix + selectedPlugin.execute(params);
            }
            return fallbackPrefix
                    + "I'm sorry, I don't have specific advice for that. Try asking about diet, sleep, or medicine.";
        }

        // 1. Tool Selection (MCP-style)

        // Intelligent Tool Switching
        String toolName = "advice_database";
        if (userMessage.toLowerCase().contains("prescription") ||
                userMessage.toLowerCase().contains("medicine") ||
                userMessage.toLowerCase().contains("mg")) {
            toolName = "prescription_expert";
        }

        final String finalToolName = toolName;
        Plugin selectedPlugin = plugins.stream()
                .filter(p -> p.getName().equals(finalToolName))
                .findFirst()
                .orElse(null);

        String context = "";
        if (selectedPlugin != null) {
            logger.info("AI selecting tool: {}", selectedPlugin.getName());
            Map<String, Object> params = new HashMap<>();
            params.put("query", userMessage); // Pass full message for better plugin context
            context = "Related knowledge from our " + selectedPlugin.getName() + ": " + selectedPlugin.execute(params);
        }

        // 2. Real Gemini Call (Direct REST)
        return callGemini(userMessage, context);
    }

    private String callGemini(String message, String context) {
        try {
            String url = "https://generativelanguage.googleapis.com/v1beta/models/gemini-1.5-flash:generateContent?key="
                    + apiKey;

            Map<String, Object> textPart = new HashMap<>();
            textPart.put("text", "Context: " + context + "\nUser Question: " + message
                    + "\nInstruction: Provide a friendly health advice based on the context or your general knowledge.");

            Map<String, Object> part = new HashMap<>();
            part.put("parts", List.of(textPart));

            Map<String, Object> contents = new HashMap<>();
            contents.put("contents", List.of(part));

            org.springframework.web.client.RestTemplate restTemplate = new org.springframework.web.client.RestTemplate();
            Map<String, Object> response = restTemplate.postForObject(url, contents, Map.class);

            // Extract text from Gemini response structure
            List candidates = (List) response.get("candidates");
            Map candidate = (Map) candidates.get(0);
            Map content = (Map) candidate.get("content");
            List parts = (List) content.get("parts");
            Map resultPart = (Map) parts.get(0);

            return (String) resultPart.get("text");
        } catch (Exception e) {
            logger.error("Gemini API call failed", e);
            return "I consulted my internal database, but the AI brain is currently unavailable. " +
                    (context.isEmpty() ? "Try again later!" : "Here is what I found internally: " + context);
        }
    }

}
