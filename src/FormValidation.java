import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class FormValidation extends Application {

    public void start(Stage stage) {

        Label nameLabel = new Label("Name");
        TextField name = new TextField();

        Label emailLabel = new Label("Email");
        TextField email = new TextField();

        Label passLabel = new Label("Password");
        PasswordField password = new PasswordField();

        Button btn = new Button("Submit");
        Label msg = new Label();

        btn.setOnAction(e -> {

            if (name.getText().isEmpty()
                    || email.getText().isEmpty()
                    || password.getText().isEmpty()) {

                msg.setText("Fill all fields");
            }
            else if (!email.getText().contains("@")) {

                msg.setText("Invalid email");
            }
            else if (password.getText().length() < 6) {

                msg.setText("Password too short");
            }
            else {
                msg.setText("Success!");
            }
        });
        VBox root = new VBox(10);
        root.getChildren().addAll(
                nameLabel, name,
                emailLabel, email,
                passLabel, password,
                btn, msg
        );
        Scene scene = new Scene(root, 300, 250);
        stage.setScene(scene);
        stage.setTitle("Form Validation");
        stage.show();
    }
    public static void main(String[] args) {
        launch();
    }
}