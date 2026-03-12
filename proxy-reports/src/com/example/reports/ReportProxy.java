package com.example.reports;

/**
 * Proxy: guards access to a RealReport and lazy-loads it on first authorised access.
 * The same RealReport instance is reused for all subsequent calls (caching).
 */
public class ReportProxy implements Report {

    private final String reportId;
    private final String title;
    private final String classification;
    private final AccessControl accessControl = new AccessControl();

    // Null until the report is accessed by an authorised user for the first time.
    private RealReport realReport = null;

    public ReportProxy(String reportId, String title, String classification) {
        this.reportId = reportId;
        this.title = title;
        this.classification = classification;
    }

    @Override
    public void display(User user) {
        if (!accessControl.canAccess(user, classification)) {
            System.out.println("[proxy] ACCESS DENIED: " + user.getName()
                    + " (" + user.getRole() + ") is not allowed to view "
                    + classification + " report '" + title + "'");
            return;
        }

        if (realReport == null) {
            System.out.println("[proxy] Lazy-loading '" + title + "' for the first time...");
            realReport = new RealReport(reportId, title, classification);
        } else {
            System.out.println("[proxy] Serving cached copy of '" + title + "'");
        }

        realReport.display(user);
    }
}
