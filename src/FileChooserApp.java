import javafx.application.Application;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;

import java.io.File;

public class FileChooserApp extends Application {

    public void start(Stage stage) {

        Button btn = new Button("Choose File");

        Label title = new Label("Select a file:");
        Label result = new Label("No file selected");

        FileChooser fileChooser = new FileChooser();

        btn.setOnAction(e -> {

            File file = fileChooser.showOpenDialog(stage);

            if (file != null) {
                result.setText("Selected file: " + file.getName());
            } else {
                result.setText("No file selected");
            }
        });

        VBox root = new VBox(10);
        root.getChildren().addAll(title, btn, result);

        stage.setScene(new Scene(root, 400, 200));
        stage.setTitle("File Chooser");
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}