package com.healthadvisor.controller;

import com.healthadvisor.service.AiAdvisorService;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/ai")
public class AiController {

    private final AiAdvisorService aiAdvisorService;

    public AiController(AiAdvisorService aiAdvisorService) {
        this.aiAdvisorService = aiAdvisorService;
    }

    @PostMapping("/chat")
    public Map<String, String> chat(@RequestBody Map<String, String> request) {
        String userMessage = request.get("message");
        String response = aiAdvisorService.chat(userMessage);

        Map<String, String> result = new HashMap<>();
        result.put("response", response);
        return result;
    }
}
