package com.Tboworst.controller;

import com.Tboworst.model.Issue;
import com.Tboworst.model.Report;
import com.Tboworst.model.CategorySummary;
import com.Tboworst.service.*;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/reports")
public class ReportController {

    private final PdfExtractor pdfExtractor;
    private final SentenceSplitter sentenceSplitter;
    private final IssueCategorizer issueCategorizer;
    private final SeverityAssessor severityAssessor;
    private final Summarizer summarizer;
    private final ReportGenerator reportGenerator;

    public ReportController(PdfExtractor pdfExtractor,
                            SentenceSplitter sentenceSplitter,
                            IssueCategorizer issueCategorizer,
                            SeverityAssessor severityAssessor,
                            Summarizer summarizer,
                            ReportGenerator reportGenerator) {
        this.pdfExtractor = pdfExtractor;
        this.sentenceSplitter = sentenceSplitter;
        this.issueCategorizer = issueCategorizer;
        this.severityAssessor = severityAssessor;
        this.summarizer = summarizer;
        this.reportGenerator = reportGenerator;
    }

    @PostMapping("/analyze")
    public ResponseEntity<Report> analyze(
            @RequestParam("file") MultipartFile file,
            @RequestParam("propertyId") String propertyId
    ) {
        try {
            String text = pdfExtractor.extractText(file.getInputStream());
            List<String> sentences = sentenceSplitter.splitIntoSentences(text);

            List<Issue> issues = issueCategorizer.categorize(sentences);
            List<Issue> updatedIssues = new ArrayList<>();

            // update severities using SeverityAssessor
            for (Issue issue : issues) {
                issue.setSeverity(severityAssessor.assessSeverity(issue.getText()));
                updatedIssues.add(issue);
            }

            List<CategorySummary> summaries = summarizer.summarizeByCategory(updatedIssues);
            Report report = reportGenerator.buildReport(propertyId,summaries);

            return ResponseEntity.ok(report);
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.badRequest().build();
        }
    }
}
