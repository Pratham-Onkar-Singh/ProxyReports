package com.example.reports;

/**
 * Viewer depends only on the Report interface — it is unaware of whether
 * it is talking to a proxy or a real report.
 */
public class ReportViewer {

    public void open(Report report, User user) {
        report.display(user);
    }
}
