package keeper.linkkeeper;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import javax.swing.*;
import java.io.IOException;

public class HelloApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        Label label = new Label("Введите ссылку");

        TextField textField = new TextField();
        textField.setPromptText("Введите ссылку");
        textField.setPrefWidth(200);
        StackPane root = new StackPane(label);
        Button input = new Button("Сохранить ссылку");
        input.setOnAction(event -> {
            String inputText = textField.getText().trim();
        });
        VBox vbox = new VBox(10, label, textField, input);
        root.setPadding(new Insets(20));
        Scene scene = new Scene(vbox);
        stage.setScene(scene);
        stage.setTitle("Java FX");
        stage.show();
    }

    public static void main(String[] args) {
        launch();
        System.out.println("Hello World!");
    }
}