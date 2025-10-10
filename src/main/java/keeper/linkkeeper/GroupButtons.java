package keeper.linkkeeper;

import javafx.scene.control.Button;
import javafx.scene.layout.HBox;

public class GroupButtons {
    public static HBox buttonPanel() {
        HBox panel = new HBox(20);
        Button saveLink = new Button("Сохранить ссылку");
        Button createGroup = new Button("Создать группу вкладок");
        saveLink.setOnAction(e -> {
            System.out.println("hello from my group button");
        });
        createGroup.setOnAction(e -> {
            System.out.println("hello from my group");
            WindowForSaveGroup.windowForSaveGroup();
        });
        panel.getChildren().addAll(createGroup, saveLink);
        return panel;
    }
}
