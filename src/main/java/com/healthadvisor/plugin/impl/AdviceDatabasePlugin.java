package com.healthadvisor.plugin.impl;

import com.healthadvisor.model.Advice;
import com.healthadvisor.plugin.Plugin;
import com.healthadvisor.repository.AdviceRepository;
import org.springframework.stereotype.Component;

import java.util.Map;
import java.util.Optional;

@Component
public class AdviceDatabasePlugin implements Plugin {

    private final AdviceRepository adviceRepository;

    public AdviceDatabasePlugin(AdviceRepository adviceRepository) {
        this.adviceRepository = adviceRepository;
    }

    @Override
    public String getName() {
        return "advice_database";
    }

    @Override
    public String getDescription() {
        return "Search for health advice in the local database by query string.";
    }

    @Override
    public Object execute(Map<String, Object> params) {
        String query = (String) params.get("query");
        if (query == null)
            return "Error: No query parameter provided.";

        Optional<Advice> advice = adviceRepository.findByKeywordIgnoreCase(query);
        return advice.map(Advice::getMessage).orElse("No specific advice found for: " + query);
    }
}
