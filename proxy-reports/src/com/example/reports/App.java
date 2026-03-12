package com.example.reports;

/**
 * Starter demo.
 *
 * CURRENT BEHAVIOR:
 * - Everyone can open everything
 * - Disk load happens on every call
 *
 * AFTER REFACTOR:
 * - Client code should use ReportProxy
 * - Unauthorized access should be blocked
 * - Real report should load lazily and ideally once per proxy
 */
public class App {

    public static void main(String[] args) {
        User student = new User("Jasleen", "STUDENT");
        User faculty = new User("Prof. Noor", "FACULTY");
        User admin = new User("Kshitij", "ADMIN");

        // Clients now hold the Report interface; concrete type is hidden behind the proxy.
        Report publicReport  = new ReportProxy("R-101", "Orientation Plan", "PUBLIC");
        Report facultyReport = new ReportProxy("R-202", "Midterm Review",   "FACULTY");
        Report adminReport   = new ReportProxy("R-303", "Budget Audit",     "ADMIN");

        ReportViewer viewer = new ReportViewer();

        System.out.println("=== CampusVault Demo ===");

        // PUBLIC — student can access; first call = lazy load
        viewer.open(publicReport, student);
        System.out.println();

        // FACULTY — student blocked by proxy (no disk load)
        viewer.open(facultyReport, student);
        System.out.println();

        // FACULTY — faculty allowed; first authorised call = lazy load
        viewer.open(facultyReport, faculty);
        System.out.println();

        // ADMIN — admin allowed; first call = lazy load
        viewer.open(adminReport, admin);
        System.out.println();

        // ADMIN — repeated call through same proxy = cached, no reload
        viewer.open(adminReport, admin);
    }
}
