package keeper.linkkeeper;

import javafx.geometry.Orientation;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.layout.FlowPane;
import javafx.stage.Stage;

public class WindowForSaveGroup {
    private static WindowForSaveGroup window;

    private WindowForSaveGroup() {
    }

    public static WindowForSaveGroup getInstance() {
        if (window == null) {
            window = new WindowForSaveGroup();
        }
        return window;
    }

    public static void windowForSaveGroup() {
        Stage window = new Stage();
        window.setTitle("Add Group");
        FlowPane root = new FlowPane(Orientation.VERTICAL, 10, 10);
        Scene scene = new Scene(root, 400, 300);
        window.setScene(scene);
        Label label = new Label("укажите имя группы");
        TextArea textArea = new TextArea("укажите имя группы");
        textArea.setPrefWidth(300);
        textArea.setPrefHeight(50);
        Button saveGroup = new Button("Сохранить");
        saveGroup.setOnAction(e -> {
            if (textArea.getText().isEmpty()) {
                label.setText("Вы не указали имя");
            } else {
                ManagerGroups.registerGroup(textArea.getText());
            }
        });
        root.getChildren().addAll(label, textArea, saveGroup);
        window.show();
    }
}