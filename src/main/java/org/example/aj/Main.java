package org.example.aj;

import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Rectangle2D;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.image.Image;
import javafx.stage.Screen;
import javafx.stage.Stage;

import java.io.IOException;

public class Main extends Application {
    @Override
    public void start(Stage окно) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(Main.class.getResource("Start.fxml"));
        Scene сцена = new Scene(fxmlLoader.load());
        окно.setTitle("Стрелочный прыжок");
        Image image = new Image(getClass().getResourceAsStream("Icon.png"));
        окно.getIcons().add(image);
        окно.setScene(сцена);
        окно.show();
    }

    public static void switchScene(ActionEvent event, String fxmlName) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(Main.class.getResource(fxmlName));
        Parent root = fxmlLoader.load();
        Node source = (Node) event.getSource();
        Scene scene = source.getScene();
        Stage stage = (Stage) scene.getWindow();
        stage.setScene(new Scene(root));
        stage.show();

        Rectangle2D screenBounds = Screen.getPrimary().getVisualBounds();
        stage.setX(screenBounds.getMinX() + (screenBounds.getWidth() - stage.getWidth()) / 2);
        stage.setY(screenBounds.getMinY() + (screenBounds.getHeight() - stage.getHeight()) / 2);
    }
    public static void alertCatch(String title, String headerText, String contentText) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(title);
        alert.setHeaderText(headerText);
        alert.setContentText(contentText);
        alert.show();
    }
    public static void switchSceneWithAlertCatch(ActionEvent event, String fxmlName, String title, String headerText, String contentText, boolean showError) {
        try {
            Main.switchScene(event, fxmlName);
        } catch (IOException e) {
            String fullTitle = showError ? title + " " + e.getMessage() + "!" : title;
            Main.alertCatch(fullTitle, headerText, contentText);
        }
    }
    public static void switchSceneWithAlertCatch(ActionEvent event, String fxmlName, String title, String headerText, String contentText) {
        switchSceneWithAlertCatch(event, fxmlName, title, headerText, contentText, true);
    }

}