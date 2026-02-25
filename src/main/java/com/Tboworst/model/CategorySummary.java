package com.Tboworst.model;

import java.util.ArrayList;
import java.util.List;

public class CategorySummary {

    private IssueCategory category;
    private List<Issue> issues;
    private String summaryText;

    public CategorySummary() {
        // for JSON
        this.issues = new ArrayList<>();
    }

    public CategorySummary(IssueCategory category) {
        this.category = category;
        this.issues = new ArrayList<>();
    }

    public IssueCategory getCategory() {
        return category;
    }

    public void setCategory(IssueCategory category) {
        this.category = category;
    }

    public List<Issue> getIssues() {
        return issues;
    }

    public void setIssues(List<Issue> issues) {
        this.issues = issues;
    }

    public void addIssue(Issue issue) {
        this.issues.add(issue);
    }

    public String getSummaryText() {
        return summaryText;
    }

    public void setSummaryText(String summaryText) {
        this.summaryText = summaryText;
    }
}
