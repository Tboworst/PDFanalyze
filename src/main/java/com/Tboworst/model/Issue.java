package com.Tboworst.model;

import com.Tboworst.model.IssueCategory;
import com.Tboworst.model.SeverityLevel;

public class Issue {

    private String text;
    private IssueCategory category;
    private SeverityLevel severity;
    private int sourcePage;

    public Issue(){

    }

    public Issue(String text,IssueCategory category,SeverityLevel severity,int sourcePage)
    {
        this.text = text;
        this.category = category;
        this.severity = severity;
        this.sourcePage = sourcePage;
    }

    public void setText(String text)
    {
        this.text = text;

    }

    public void setCategory(IssueCategory category)
    {
        this.category = category;

    }

    public void setSeverity(SeverityLevel severity)
    {
        this.severity = severity;
    }

    public void setSourcePage(int sourcePage)
    {
        this.sourcePage = sourcePage;
    }


    public String getText()
    {
        return text;
    }

    public IssueCategory getCategory()
    {
        return category;
    }

    public SeverityLevel getSeverity()
    {
        return severity;
    }

    public int getSourcePage()
    {
        return sourcePage;
    }
}
