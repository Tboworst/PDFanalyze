package com.Tboworst.service;

import com.Tboworst.model.SeverityLevel;
import org.springframework.stereotype.Service;

@Service
public class SeverityAssessor {

    public SeverityLevel assessSeverity(String issueText) {
        if (issueText == null) {
            return SeverityLevel.LOW;
        }

        String lower = issueText.toLowerCase();

        if (lower.contains("structural")
                || lower.contains("major")
                || lower.contains("significant")
                || lower.contains("urgent")
                || lower.contains("water intrusion")
                || lower.contains("foundation crack")
        ) {
            return SeverityLevel.HIGH;
        }

        if (lower.contains("unsafe") || lower.contains("hazard")) {
            return SeverityLevel.CRITICAL;
        }

        if (lower.contains("minor")
                || lower.contains("cosmetic")
                || lower.contains("small")
                || lower.contains("paint")
        ) {
            return SeverityLevel.LOW;
        }

        return SeverityLevel.MEDIUM;
    }
}
