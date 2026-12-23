package model;

public record Opportunity(String id, Company company, String position, int capacity) {
    public Opportunity {
        if (capacity < 1) throw new IllegalArgumentException("Capacity must be positive");
    }
}
