# ITMS starter

Open the folder containing src. Use JDK 21 or newer. In a terminal in this folder run

    javac --release 21 -d out -sourcepath src src/Main.java
    java -cp out Main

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
