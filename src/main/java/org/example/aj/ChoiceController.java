package org.example.aj;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.text.Text;

public class ChoiceController {
    @FXML
    Text c, d, e, f, g, h;

    public void initialize() {
        f.setText("Лучший результат:"+Settings.ЛёгкийРезультат);
        g.setText("Лучший результат:"+Settings.СреднийРезультат);
        h.setText("Лучший результат:"+Settings.СложныйРезультат);
    }
    @FXML
    protected void easy(ActionEvent event) {
        Settings.Сложность = 1;
        Main.switchSceneWithAlertCatch(event, "Main.fxml", "Ой, ошибка ", null, "Попробуй ещё раз!");
    }

    @FXML
    protected void normal(ActionEvent event) {
        Settings.Сложность = 2;
        Main.switchSceneWithAlertCatch(event, "Main.fxml", "Ой, ошибка ", null, "Попробуй ещё раз!");
    }

    @FXML
    protected void hard(ActionEvent event) {
        Settings.Сложность = 3;
        Main.switchSceneWithAlertCatch(event, "Main.fxml", "Ой, ошибка ", null, "Попробуй ещё раз!");
    }
    /**
     *
     *
     */
    @FXML
    protected void back(ActionEvent event) {
        Main.switchSceneWithAlertCatch(event, "Start.fxml", "Ой, ошибка ", null, "Попробуй ещё раз!");
    }
}
