package org.example.aj;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Rectangle2D;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.text.Text;
import javafx.stage.Screen;
import javafx.stage.Stage;

import java.io.IOException;

public class ChoiceController {
    @FXML
    Text c, d, e, f, g, h;

    public void initialize() {
        f.setText("Лучший результат:");
        g.setText("Лучший результат:");
        h.setText("Лучший результат:");
    }
    @FXML
    protected void easy() {

    }

    @FXML
    protected void normal() {

    }

    @FXML
    protected void hard() {

    }
    @FXML
    protected void back(ActionEvent event) {
        FXMLLoader fxmlLoader = new FXMLLoader(Main.class.getResource("Start.fxml"));
        try {
//            if (fxmlLoader.equals(new FXMLLoader(Main.class.getResource("Choice.fxml")))) throw new IOException();
//            ChoiceController controller = fxmlLoader.getController();
//            controller.initialize();

            Parent root = fxmlLoader.load();
            Button button = (Button) event.getSource();
            Scene scene = button.getScene();
            Stage stage = (Stage) scene.getWindow();
            stage.setScene(new Scene(root));
            stage.show();

            Rectangle2D screenBounds = Screen.getPrimary().getVisualBounds();
            stage.setX(screenBounds.getMinX() + (screenBounds.getWidth() - stage.getWidth()) / 2);
            stage.setY(screenBounds.getMinY() + (screenBounds.getHeight() - stage.getHeight()) / 2);

        } catch (IOException e) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Ой, Игра не запустилась!");
            alert.setHeaderText(null);
            alert.setContentText("Попробуй запустить ещё раз.");
            alert.show();
        }
    }
}
