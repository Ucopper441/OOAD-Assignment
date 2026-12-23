package model;

public class Application {
    public enum Status { PENDING, APPROVED, REJECTED, CANCELLED }
    private final Student student;
    private final Opportunity opportunity;
    private Status status = Status.PENDING;

    public Application(Student student, Opportunity opportunity) {
        this.student = student;
        this.opportunity = opportunity;
    }

    public Student getStudent() { return student; }
    public Opportunity getOpportunity() { return opportunity; }
    public Status getStatus() { return status; }

    public void decide(Status decision) {
        if (status != Status.PENDING || decision == null || decision == Status.PENDING)
            throw new IllegalStateException("Invalid application change");
        status = decision;
    }
}
