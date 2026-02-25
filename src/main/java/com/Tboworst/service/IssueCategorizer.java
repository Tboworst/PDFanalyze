package com.Tboworst.service;

import com.Tboworst.model.Issue;
import com.Tboworst.model.IssueCategory;
import com.Tboworst.model.SeverityLevel;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class IssueCategorizer {

    private final Map<IssueCategory, List<String>> categoryKeywords;

    public IssueCategorizer() {
        this.categoryKeywords = new EnumMap<>(IssueCategory.class);
        initKeywords();
    }

    private void initKeywords() {
        categoryKeywords.put(
                IssueCategory.ROOFING,
                Arrays.asList("roof", "shingle", "leak", "gutter", "attic", "soffit", "flashing")
        );
        categoryKeywords.put(
                IssueCategory.PLUMBING,
                Arrays.asList("pipe", "plumbing", "faucet", "drain", "sewer", "water pressure", "leak", "toilet", "sink")
        );
        categoryKeywords.put(
                IssueCategory.ELECTRICAL,
                Arrays.asList("electrical", "panel", "breaker", "wire", "outlet", "gfci", "circuit")
        );
        categoryKeywords.put(
                IssueCategory.STRUCTURAL,
                Arrays.asList("foundation", "crack", "settling", "structural", "beam", "joist", "load-bearing", "shift")
        );
        categoryKeywords.put(
                IssueCategory.COSMETIC,
                Arrays.asList("paint", "flooring", "carpet", "cosmetic", "stain", "outdated", "finish")
        );
        categoryKeywords.put(
                IssueCategory.OTHER,
                Collections.emptyList()
        );
    }

    public List<Issue> categorize(List<String> sentences) {
        List<Issue> issues = new ArrayList<>();
        if (sentences == null) {
            return issues;
        }

        for (String sentence : sentences) {
            String lower = sentence.toLowerCase(Locale.ROOT);
            IssueCategory category = findCategory(lower);
            Issue issue = new Issue(sentence, category, SeverityLevel.MEDIUM, 0);
            issues.add(issue);
        }

        return issues;
    }

    private IssueCategory findCategory(String text) {
        for (Map.Entry<IssueCategory, List<String>> entry : categoryKeywords.entrySet()) {
            IssueCategory category = entry.getKey();
            if (category == IssueCategory.OTHER) {
                continue;
            }
            for (String keyword : entry.getValue()) {
                if (text.contains(keyword.toLowerCase(Locale.ROOT))) {
                    return category;
                }
            }
        }
        return IssueCategory.OTHER;
    }
}
