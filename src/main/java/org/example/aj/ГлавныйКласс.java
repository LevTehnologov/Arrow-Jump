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

public class ГлавныйКласс extends Application {
    @Override
    public void start(Stage окно) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(ГлавныйКласс.class.getResource("Start.fxml"));
        Scene сцена = new Scene(fxmlLoader.load());
        окно.setTitle("Стрелочный прыжок");
        Image иконка = new Image(getClass().getResourceAsStream("Icon.png"));
        окно.getIcons().add(иконка);
        окно.setScene(сцена);
        окно.show();
    }

    public static void поменятьСцену(ActionEvent event, String fxmlName) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(ГлавныйКласс.class.getResource(fxmlName));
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
    public static void пойматьАлертом(String title, String headerText, String contentText) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(title);
        alert.setHeaderText(headerText);
        alert.setContentText(contentText);
        alert.show();
    }
    public static void switchSceneWithAlertCatch(ActionEvent event, String fxmlName, String title, String headerText, String contentText, boolean showError) {
        try {
            ГлавныйКласс.поменятьСцену(event, fxmlName);
        } catch (IOException e) {
            String fullTitle = showError ? title + " " + e.getMessage() + "!" : title;
            ГлавныйКласс.пойматьАлертом(fullTitle, headerText, contentText);
        }
    }
    public static void switchSceneWithAlertCatch(ActionEvent event, String fxmlName, String title, String headerText, String contentText) {
        switchSceneWithAlertCatch(event, fxmlName, title, headerText, contentText, true);
    }
    public static void switchSceneWithAlertCatch(ActionEvent event, String fxmlName, IOException e, String headerText, String contentText) {
        switchSceneWithAlertCatch(event, fxmlName, "Ой, ошибка"+e.getMessage()+"!", headerText, contentText, true);
    }
}