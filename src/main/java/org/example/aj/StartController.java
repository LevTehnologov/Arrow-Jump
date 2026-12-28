package org.example.aj;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.text.Text;

public class StartController {
    @FXML
    Text a, b;

    @FXML
    private void playButtonClick(ActionEvent event) {
        ГлавныйКласс.switchSceneWithAlertCatch(event, "Choice.fxml", "Ой, ошибка ", null, "Попробуй ещё раз!");
    }
}
