package com.Tboworst.service;

import com.Tboworst.model.CategorySummary;
import com.Tboworst.model.Issue;
import com.Tboworst.model.IssueCategory;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class Summarizer {

    public List<CategorySummary> summarizeByCategory(List<Issue> issues) {
        List<CategorySummary> summaries = new ArrayList<>();
        if (issues == null || issues.isEmpty()) {
            return summaries;
        }

        Map<IssueCategory, CategorySummary> map =
                new EnumMap<>(IssueCategory.class);

        for (Issue issue : issues) {
            IssueCategory category = issue.getCategory();
            CategorySummary summary = map.get(category);
            if (summary == null) {
                summary = new CategorySummary(category);
                map.put(category, summary);
            }
            summary.addIssue(issue);
        }

        for (CategorySummary summary : map.values()) {
            String summaryText = buildSummaryText(summary.getIssues());
            summary.setSummaryText(summaryText);
            summaries.add(summary);
        }

        return summaries;
    }

    private String buildSummaryText(List<Issue> issues) {
        if (issues == null || issues.isEmpty()) {
            return "No issues found.";
        }

        StringBuilder sb = new StringBuilder();
        int limit = Math.min(3, issues.size());
        for (int i = 0; i < limit; i++) {
            Issue issue = issues.get(i);
            sb.append("- ").append(issue.getText());
            sb.append(" (").append(issue.getSeverity()).append(")");
            if (i < limit - 1) {
                sb.append("\n");
            }
        }

        if (issues.size() > limit) {
            sb.append("\n...and ").append(issues.size() - limit).append(" more issues.");
        }

        return sb.toString();
    }
}
