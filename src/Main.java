import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;
import view.RoleSelection;

public class Main extends Application {
    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage window) {
        window.setTitle("ITMS");
        window.setScene(new Scene(new RoleSelection(), 650, 460));
        window.setMinWidth(540);
        window.setMinHeight(440);
        window.show();
    }
}
