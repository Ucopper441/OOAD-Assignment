package model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PlacementTest {
    private final Company company = new Company("C", "Test Company");
    private final CompanySupervisor author = new CompanySupervisor("B", "Wong", company);
    private final AcademicSupervisor lecturer = new AcademicSupervisor("A", "Sarah");
    private final Application application = new Application(
            new Student("S", "Ali"), new Opportunity("O", company, "Developer", 1));
    private final FinalEvaluation result = new FinalEvaluation(5, 4, 5, "Great teamwork");

    private Placement assignedPlacement() {
        application.decide(Application.Status.APPROVED);
        Placement placement = new Placement(application, lecturer);
        placement.assignCompanySupervisor(author);
        return placement;
    }

    @Test
    void pendingApplicationCannotBecomePlacement() {
        assertThrows(IllegalArgumentException.class, () -> new Placement(application, lecturer));
    }

    @Test
    void assignedSupervisorCanEvaluate() {
        Placement placement = assignedPlacement();
        placement.submitEvaluation(author, result);
        assertEquals(result, placement.getEvaluation());
    }

    @Test
    void duplicateCannotReplaceOriginal() {
        Placement placement = assignedPlacement();
        placement.submitEvaluation(author, result);
        var second = new FinalEvaluation(3, 3, 3, "Another submission");
        assertThrows(IllegalStateException.class, () -> placement.submitEvaluation(author, second));
        assertSame(result, placement.getEvaluation());
    }

    @Test
    void anotherSupervisorAtSameCompanyCannotEvaluate() {
        Placement placement = assignedPlacement();
        var other = new CompanySupervisor("B2", "Lim", company);
        assertThrows(IllegalArgumentException.class, () -> placement.submitEvaluation(other, result));
        assertNull(placement.getEvaluation());
    }

    @Test
    void scoresAndCommentAreValidated() {
        assertThrows(IllegalArgumentException.class, () -> new FinalEvaluation(0, 3, 4, "Good"));
        assertThrows(IllegalArgumentException.class, () -> new FinalEvaluation(4, 6, 3, "Good"));
        assertThrows(IllegalArgumentException.class, () -> new FinalEvaluation(4, 3, 6, "Good"));
        assertThrows(IllegalArgumentException.class, () -> new FinalEvaluation(4, 3, 5, " "));
    }
}
