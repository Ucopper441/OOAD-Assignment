package data;

import model.*;
import java.util.*;

public final class DataStore {
    private static final DataStore INSTANCE = new DataStore();
    public static DataStore getInstance() { return INSTANCE; }

    public final List<User> users = new ArrayList<>();
    public final List<Company> companies = new ArrayList<>();
    public final List<Opportunity> opportunities = new ArrayList<>();
    public final List<Application> applications = new ArrayList<>();
    public final List<Placement> placements = new ArrayList<>();

    private DataStore() {
        Company company = new Company("C01", "Example Tech");
        companies.add(company);
        Student ali = new Student("S01", "Ali");
        Student siti = new Student("S02", "Siti");
        AcademicSupervisor sarah = new AcademicSupervisor("A01", "Dr Sarah");
        CompanySupervisor wong = new CompanySupervisor("B01", "Mr Wong", company);
        users.addAll(List.of(ali, siti, sarah, wong,
                new CompanySupervisor("B02", "Ms Lim", company),
                new Coordinator("K01", "Ms Tan")));
        Opportunity dev = new Opportunity("O01", company, "Developer", 1);
        opportunities.add(dev);
        opportunities.add(new Opportunity("O02", company, "IT Support", 2));
        Application approved = new Application(ali, dev);
        approved.decide(Application.Status.APPROVED);
        applications.add(approved);
        applications.add(new Application(siti, dev));
        Placement placement = new Placement(approved, sarah);
        placement.assignCompanySupervisor(wong);
        placements.add(placement);
    }
}
