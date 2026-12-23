package controller;

import data.DataStore;
import model.*;
import java.util.List;

public class CompanySupervisorController {
    public List<Placement> getPlacements(CompanySupervisor supervisor) {
        return DataStore.getInstance().placements.stream()
                .filter(p -> supervisor != null && p.getCompanySupervisor() == supervisor)
                .toList();
    }
}
