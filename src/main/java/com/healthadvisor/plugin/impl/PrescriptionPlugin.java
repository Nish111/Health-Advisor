package com.healthadvisor.plugin.impl;

import com.healthadvisor.plugin.Plugin;
import org.springframework.stereotype.Component;

import java.util.Map;

@Component
public class PrescriptionPlugin implements Plugin {

    @Override
    public String getName() {
        return "prescription_expert";
    }

    @Override
    public String getDescription() {
        return "Interpret prescriptions and provide patient care advice based on medication names.";
    }

    @Override
    public Object execute(Map<String, Object> params) {
        String prescription = (String) params.get("query");
        if (prescription == null)
            return "No prescription data provided.";

        String lower = prescription.toLowerCase();

        if (lower.contains("amoxicillin") || lower.contains("antibiotic")) {
            return "Amoxicillin Advice: Finish the entire course even if you feel better. Take with food to avoid stomach upset. Watch for rashes.";
        }
        if (lower.contains("paracetamol") || lower.contains("tylenol")) {
            return "Paracetamol Advice: Do not exceed 4g in 24 hours. Avoid alcohol. Effective for mild pain and fever.";
        }
        if (lower.contains("insulin") || lower.contains("metformin")) {
            return "Diabetes Meds Advice: Monitor blood sugar regularly. Always carry a fast-acting sugar source for emergencies.";
        }

        return "Prescription Insight: Please consult your doctor for exact instructions. Ensure you understand the dosage and potential side effects.";
    }
}
