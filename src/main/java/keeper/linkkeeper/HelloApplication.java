package keeper.linkkeeper;

import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Orientation;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;

import javafx.scene.layout.FlowPane;
import javafx.stage.Stage;

import java.util.Arrays;
import java.util.List;

public class HelloApplication extends Application {
    public static void main(String[] args) {
        launch();
        System.out.println("Hello World!");
        //ManagerGroups.registerGroup("my like");
        List<String> names = ManagerGroups.groupList().stream().map(Group::getGroupName).toList();
        System.out.println(Arrays.toString(names.toArray()));
        ManagerGroups.deleteGroup("поисковики");
        System.out.println(ManagerLinks.getLinks());
    }

    @Override
    public void start(Stage stage) {
        stage.setTitle("Links Keeper");

        FlowPane root = new FlowPane(Orientation.VERTICAL, 10, 10);
        root.setAlignment(Pos.CENTER);

        Scene scene = new Scene(root, 400, 300);
        stage.setScene(scene);

        Label label = new Label("Добавить ссылку");

        List<String> names = ManagerGroups.groupList().stream().map(Group::getGroupName).toList();
        ObservableList<String> observableList = FXCollections.observableList(names);
        ListView<String> listView = new ListView(observableList);
        listView.setPrefSize(100, 100);
        MultipleSelectionModel<String> selectionModel = listView.getSelectionModel();

        root.getChildren().addAll(label, GroupButtons.buttonPanel(), listView);
        stage.show();
    }
}