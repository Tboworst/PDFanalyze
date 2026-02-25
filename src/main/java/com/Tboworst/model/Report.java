package com.Tboworst.model;

import java.util.ArrayList;
import java.util.List;

public class Report {

    private String propertyId;
    private List<CategorySummary> categorySummaries;
    private SeverityLevel overallRisk;

    public Report() {
        this.categorySummaries = new ArrayList<>();
        this.overallRisk = SeverityLevel.LOW;
    }

    public Report(String propertyId) {
        this.propertyId = propertyId;
        this.categorySummaries = new ArrayList<>();
        this.overallRisk = SeverityLevel.LOW;
    }

    public String getPropertyId() {
        return propertyId;
    }

    public void setPropertyId(String propertyId) {
        this.propertyId = propertyId;
    }

    public List<CategorySummary> getCategorySummaries() {
        return categorySummaries;
    }

    public void setCategorySummaries(List<CategorySummary> categorySummaries) {
        this.categorySummaries = categorySummaries;
    }

    public void addCategorySummary(CategorySummary summary) {
        this.categorySummaries.add(summary);
    }

    public SeverityLevel getOverallRisk() {
        return overallRisk;
    }

    public void setOverallRisk(SeverityLevel overallRisk) {
        this.overallRisk = overallRisk;
    }
}
