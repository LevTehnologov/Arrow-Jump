package org.example.aj;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.image.Image;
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
}