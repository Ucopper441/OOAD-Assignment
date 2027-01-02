package model;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Placement {
    private final Application application;
    private final AcademicSupervisor academicSupervisor;
    private CompanySupervisor companySupervisor;
    private FinalEvaluation evaluation;
    private final List<WeeklyReport> reports = new ArrayList<>();

    public Placement(Application application, AcademicSupervisor supervisor) {
        if (application.getStatus() != Application.Status.APPROVED)
            throw new IllegalArgumentException("Approval required");
        this.application = application;
        academicSupervisor = Objects.requireNonNull(supervisor);
    }

    public Application getApplication() { return application; }
    public Student getStudent() { return application.getStudent(); }
    public AcademicSupervisor getAcademicSupervisor() { return academicSupervisor; }
    public CompanySupervisor getCompanySupervisor() { return companySupervisor; }
    public FinalEvaluation getEvaluation() { return evaluation; }
    public List<WeeklyReport> getReports() { return List.copyOf(reports); }

    public void assignCompanySupervisor(CompanySupervisor supervisor) {
        if (!application.getOpportunity().company().equals(supervisor.getCompany()))
            throw new IllegalArgumentException("Choose a supervisor at this company");
        companySupervisor = supervisor;
    }

    public void submitEvaluation(CompanySupervisor author, FinalEvaluation result) {
        if (author == null || author != companySupervisor)
            throw new IllegalArgumentException("Only the assigned supervisor can evaluate");
        if (evaluation != null) throw new IllegalStateException("Already evaluated");
        evaluation = Objects.requireNonNull(result);
    }

    public WeeklyReport submitReport(int week, String summary) {
        if (week < 1) {
            throw new IllegalArgumentException("Week number must be 1 or greater.");
        }
        if (summary == null || summary.isBlank()) {
            throw new IllegalArgumentException("Report summary cannot be empty.");
        }
        for (int i = 0; i < reports.size(); i++) {
            WeeklyReport existing = reports.get(i);
            if (existing.week() == week) {
                if (existing.status() != WeeklyReport.Status.REVISION_REQUIRED) {
                    throw new IllegalStateException(
                            "Week " + week + " report already exists and is not marked for revision.");
                }
                WeeklyReport revised = new WeeklyReport(week, summary.trim(), WeeklyReport.Status.PENDING, "");
                reports.set(i, revised);
                return revised;
            }
        }
        WeeklyReport report = new WeeklyReport(week, summary.trim(), WeeklyReport.Status.PENDING, "");
        reports.add(report);
        return report;
    }
}