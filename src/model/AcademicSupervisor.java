package model;

public final class AcademicSupervisor extends User {
    public AcademicSupervisor(String id, String name) {
        super(id, name);
    }

    @Override public String getRole() { return "Academic Supervisor"; }
}
