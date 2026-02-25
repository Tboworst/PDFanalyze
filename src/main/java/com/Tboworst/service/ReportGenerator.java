package com.Tboworst.service;

import com.Tboworst.model.CategorySummary;
import com.Tboworst.model.Report;
import com.Tboworst.model.Issue;
import com.Tboworst.model.SeverityLevel;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ReportGenerator {

    public Report buildReport(String propertyId, List<CategorySummary> summaries) {
        Report report = new Report(propertyId);

        if (summaries != null) {
            for (CategorySummary summary : summaries) {
                report.addCategorySummary(summary);
            }
        }

        SeverityLevel overall = computeOverallRisk(summaries);
        report.setOverallRisk(overall);

        return report;
    }

    private SeverityLevel computeOverallRisk(List<CategorySummary> summaries) {
        SeverityLevel highest = SeverityLevel.LOW;
        if (summaries == null) {
            return highest;
        }

        for (CategorySummary summary : summaries) {
            List<Issue> issues = summary.getIssues();
            if (issues == null) {
                continue;
            }
            for (Issue issue : issues) {
                SeverityLevel level = issue.getSeverity();
                if (level.ordinal() > highest.ordinal()) {
                    highest = level;
                }
            }
        }

        return highest;
    }
}

