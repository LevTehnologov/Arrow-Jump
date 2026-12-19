package org.example.aj;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.image.ImageView;
import javafx.scene.text.Text;

public class MainController {
    @FXML
    protected Text счёт;
    @FXML
    protected ImageView персонаж;

    public void initialize() {
        if (Settings.Сложность == 1) счёт.setText("Счёт: " + Settings.ЛёгкийРезультат);
        if (Settings.Сложность == 2) счёт.setText("Счёт: " + Settings.СреднийРезультат);
        if (Settings.Сложность == 3) счёт.setText("Счёт: " + Settings.СложныйРезультат);
    }
    @FXML
    private void Стопандрр() {
        Main.switchSceneWithAlertCatch(new ActionEvent(счёт, null), "Choice.fxml", "Ой, ошибка ", null, "Попробуй ещё раз!");
    }
}
