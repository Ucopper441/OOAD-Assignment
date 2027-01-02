package controller;

import java.util.List;
import java.util.Optional;

import data.DataStore;
import model.Application;
import model.Opportunity;
import model.Placement;
import model.Student;
import model.WeeklyReport;

public class StudentController {
    private final DataStore store = DataStore.getInstance();

    /** Browse all available placement opportunities. */
    public List<Opportunity> getOpportunities() {
        return List.copyOf(store.opportunities);
    }

    /** Get all applications submitted by this student. */
    public List<Application> getApplicationsFor(Student student) {
        return store.applications.stream()
                .filter(a -> a.getStudent().equals(student))
                .toList();
    }

    /** Get the student's approved placement, if one exists. */
    public Optional<Placement> getPlacementFor(Student student) {
        return store.placements.stream()
                .filter(p -> p.getStudent().equals(student))
                .findFirst();
    }

    /**
     * Apply for an opportunity (matches Sequence 01).
     * Creates a new Application with default status PENDING and adds it to DataStore.
     */
    public Application apply(Student student, Opportunity opportunity) {
        if (student == null || opportunity == null) {
            throw new IllegalArgumentException("Student and opportunity are required.");
        }
        boolean alreadyApplied = store.applications.stream()
                .anyMatch(a -> a.getStudent().equals(student)
                        && a.getOpportunity().equals(opportunity)
                        && (a.getStatus() == Application.Status.PENDING
                            || a.getStatus() == Application.Status.APPROVED));
        if (alreadyApplied) {
            throw new IllegalStateException("You already have an active application for " + opportunity);
        }

        Application application = new Application(student, opportunity);
        store.applications.add(application);
        return application;
    }

    /**
     * Submit or revise a weekly report for an approved placement.
     */
    public WeeklyReport submitWeeklyReport(Student student, int week, String summary) {
        Placement placement = getPlacementFor(student)
                .orElseThrow(() -> new IllegalStateException(
                        "You can only submit weekly reports after a placement is APPROVED."));
        return placement.submitReport(week, summary);
    }
}