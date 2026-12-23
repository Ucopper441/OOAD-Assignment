package model;

public record WeeklyReport(int week, String summary, Status status, String feedback) {
    public enum Status { PENDING, REVIEWED, REVISION_REQUIRED }
}
