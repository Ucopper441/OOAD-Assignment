package model;

public final class CompanySupervisor extends User {
    public CompanySupervisor(String id, String name, Company company) {
        super(id, name);
        this.company = company;
    }

    private final Company company;
    public Company getCompany() { return company; }

    @Override public String getRole() { return "Company Supervisor"; }
}
