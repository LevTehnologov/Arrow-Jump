package org.example.aj;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.text.Text;

public class ChoiceController {
    @FXML
    Text c, d, e, f, g, h;

    public void initialize() {
        f.setText("Лучший результат:"+ Настройки.ЛёгкийРезультат);
        g.setText("Лучший результат:"+ Настройки.СреднийРезультат);
        h.setText("Лучший результат:"+ Настройки.СложныйРезультат);
    }
    @FXML
    protected void easy(ActionEvent event) {
        Настройки.Сложность = 1;
        ГлавныйКласс.switchSceneWithAlertCatch(event, "Main.fxml", "Ой, ошибка ", null, "Попробуй ещё раз!");
    }

    @FXML
    protected void normal(ActionEvent event) {
        Настройки.Сложность = 2;
        ГлавныйКласс.switchSceneWithAlertCatch(event, "Main.fxml", "Ой, ошибка ", null, "Попробуй ещё раз!");
    }

    @FXML
    protected void hard(ActionEvent event) {
        Настройки.Сложность = 3;
        ГлавныйКласс.switchSceneWithAlertCatch(event, "Main.fxml", "Ой, ошибка ", null, "Попробуй ещё раз!");
    }
    /**
     *
     *
     */
    @FXML
    protected void back(ActionEvent event) {
        ГлавныйКласс.switchSceneWithAlertCatch(event, "Start.fxml", "Ой, ошибка ", null, "Попробуй ещё раз!");
    }
}
