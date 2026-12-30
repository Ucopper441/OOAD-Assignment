# ITMS starter

Use JDK 25 with JAVA_HOME pointing to the JDK. Open the folder containing pom.xml.
The included Maven Wrapper downloads Maven, JavaFX 25.0.2 and JUnit 5 on first use.
You need internet access for the first build and a graphical desktop to launch the app.

| Task | Windows PowerShell | Linux or macOS |
| --- | --- | --- |
| Check JDK | .\mvnw.cmd -v | ./mvnw -v |
| Build and test | .\mvnw.cmd clean verify | ./mvnw clean verify |
| Launch JavaFX | .\mvnw.cmd javafx:run | ./mvnw javafx:run |

Keep Java sources in src and JUnit tests in test with matching package paths.
Place CSS and FXML alongside their views in src/view. Maven copies them to the classpath.
Import pom.xml as a Maven project in your IDE. No separate JavaFX SDK is required.
Select Company Supervisor - Mr Wong and preview the account to see Ali.
Ms Lim has no interns. Siti has a pending application for the full Developer position.
Data resets when you close the app. Use the same user objects from DataStore.getInstance() throughout.

## Team tasks

- Student and coordinator developers share Application. Add approval checks for capacity, one placement per student and cancellation of other applications in the controller before using decide.
- Academic supervisor and student developers share Placement and WeeklyReport. Add report submission, revision and review methods. Limit supervisor changes to the assigned lecturer.
- Company supervisor developer can use CompanySupervisorController.getPlacements and Placement.submitEvaluation. Build the form and saved evaluation view.
- Add dashboards under src/view and actions under src/controller. Connect them in RoleSelection.java.

DataStore uses Singleton to share one set of sample records. Its private constructor and static getInstance method keep the app on one store.
This is starter code. Review it together, follow course rules for AI assistance and acknowledge reused work.
