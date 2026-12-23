package model;

public final class Coordinator extends User {
    public Coordinator(String id, String name) {
        super(id, name);
    }

    @Override public String getRole() { return "Coordinator"; }
}
