package org.example.aj;

import javafx.animation.AnimationTimer;
import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.image.ImageView;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Text;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * Контроллер игровой сцены.
 * <p>
 * Отвечает за:
 * <ul>
 *     <li>отображение игрока и монет на {@link #основнаяПанель};</li>
 *     <li>обработку нажатий клавиш {@link #клавиши()} и их хранения
 * <p>
 *     {@link #нажатыеКлавиши}(← ↑ ↓ →) для перемещения игрока;</li>
 *     <li>ограничение перемещения игрока границами панели;</li>
 *     <li>обнаружение столкновений игрока с едой и начисление очков;</li>
 *     <li>обновление кадров через {@link AnimationTimer}.</li>
 * </ul>
 */
public class MainController {
    /// {@link #текст} только для {@link #проиграл}
    @FXML
    private Text счёт, текст;
    @FXML
    ImageView игрок;
    @FXML
    private Button стоп, играть, вернуться;
    /// {@link #пауза} только для {@link #Стопандрр()}
    @FXML
    protected Pane основнаяПанель, пауза;

    /// {@link #счётчик} считает количество съеденой еды
    int счётчик;
    private boolean проиграл;
    AnimationTimer луп;

    long паузаПэда, последнийСпаунПэда;
    List<Еда> еда = new ArrayList<>(), наУдаление = new ArrayList<>();
    List<KeyCode> нажатыеКлавиши = new ArrayList<>();
    double скоростьТудымСюдым;
    double скоростьПэдов;

    /// пригодится для галочки :)
    Random рандом = new Random();


    public void initialize() {

        луп = new AnimationTimer() {
            @Override
            public void handle(long now) {
                обновление(now);
            }
        };
        луп.start();

        switch (Настройки.Сложность) {
            case 1 -> {
                паузаПэда = 750_000_000L;
                скоростьПэдов = 5;
                скоростьТудымСюдым = 12;
            }
            case 2 -> {
                паузаПэда = 750_000_000L;
                скоростьПэдов = 7.5;
                скоростьТудымСюдым = 10;
            }
            case 3 -> {
                паузаПэда = 500_000_000L;
                скоростьПэдов = 7.5;
                скоростьТудымСюдым = 10;
            }
        }
        клавиши();
    }

    private void обновление(long now) {
        double dx = 0;
        if (нажатыеКлавиши.contains(KeyCode.LEFT)) {
            dx -= скоростьТудымСюдым;
            игрок.setScaleX(-1);
        }
        if (нажатыеКлавиши.contains(KeyCode.RIGHT)) {
            dx += скоростьТудымСюдым;
            игрок.setScaleX(1);
        }
        if (нажатыеКлавиши.contains(KeyCode.SPACE)) Стопандрр();

        double nx = игрок.getLayoutX() + dx;
        double максX = основнаяПанель.getPrefWidth() - игрок.getFitWidth();
        if (nx > максX) nx = максX;
        if (nx < 0) nx = 0;
        игрок.setLayoutX(nx);
        for (Еда еда : еда) {
            еда.еда.setLayoutY(еда.еда.getLayoutY() + скоростьПэдов);
            if (еда.еда.getBoundsInParent().intersects(игрок.getBoundsInParent())) {
                наУдаление.add(еда);
                счёт.setText("Счёт: " + ++счётчик);
                основнаяПанель.getChildren().remove(еда.еда);
            }
            if (еда.еда.getLayoutY() > основнаяПанель.getPrefHeight() + еда.еда.getStrokeWidth()) {
                проиграл = true;
                основнаяПанель.getChildren().remove(еда.еда);
                Стопандрр();
            }
        }
        for (Еда еда : наУдаление) {
            this.еда.remove(еда);
        }
        наУдаление.clear();

        if (последнийСпаунПэда == 0) последнийСпаунПэда = now;
        if (now - последнийСпаунПэда >= паузаПэда) {
            спаунПэдов();
            последнийСпаунПэда = now;
        }
        switch (Настройки.Сложность) {
            case 1 -> {
                if (счётчик >= Настройки.ЛёгкийРезультат) Настройки.ЛёгкийРезультат = счётчик;
            }
            case 2 -> {
                if (счётчик >= Настройки.СреднийРезультат) Настройки.СреднийРезультат = счётчик;
            }
            case 3 -> {
                if (счётчик >= Настройки.СложныйРезультат) Настройки.СложныйРезультат = счётчик;
            }
        }
    }

    private void спаунПэдов() {
        Rectangle пэд = new Rectangle(100, 20, Color.WHITE);
        double x = основнаяПанель.getPrefWidth(), X = рандом.nextDouble(x - пэд.getWidth());
        пэд.setStroke(Color.BLACK);
        пэд.setStrokeWidth(3);
        пэд.setArcHeight(10);
        пэд.setArcWidth(10);
        пэд.setLayoutX(X);
        пэд.setLayoutY(-пэд.getHeight());
        еда.add(new Еда(пэд));
        основнаяПанель.getChildren().addFirst(пэд);
    }

    private void клавиши() {
        Platform.runLater(() -> {
            основнаяПанель.setFocusTraversable(true);
            основнаяПанель.requestFocus();
            основнаяПанель.getScene().setOnKeyPressed(event -> {
                if (!нажатыеКлавиши.contains(event.getCode())) {
                    нажатыеКлавиши.add(event.getCode());
                }
            });
            основнаяПанель.getScene().setOnKeyReleased(event -> нажатыеКлавиши.remove(event.getCode()));
        });
    }

    private void сброс() {
        еда.clear();
        счётчик = 0;
        счёт.setText("Счёт: 0");
        switch (Настройки.Сложность) {
            case 1 -> {
                паузаПэда = 750_000_000L;
                скоростьПэдов = 5;
                скоростьТудымСюдым = 12;
            }
            case 2 -> {
                паузаПэда = 750_000_000L;
                скоростьПэдов = 7.5;
                скоростьТудымСюдым = 10;
            }
            case 3 -> {
                паузаПэда = 500_000_000L;
                скоростьПэдов = 7.5;
                скоростьТудымСюдым = 10;
            }
        }
        if (проиграл) {
            играть.setText("Заново");
            текст.setText("Мне кажется, или ты проиграл?");
            проиграл = false;
        }
    }

    @FXML
    private void Стопандрр() {
        стоп.setDisable(true);
        пауза.setVisible(true);
        играть.setDisable(false);
        вернуться.setDisable(false);
        for (Еда еда : еда) основнаяПанель.getChildren().remove(еда.еда);
        луп.stop();
    }

    @FXML
    private void играть() {
        if (проиграл) {
            играть.setText("Играть");
            текст.setText("Мне кажется, или ты поставил игру на паузу?");
            сброс();
        }
        пауза.setVisible(false);
        стоп.setDisable(false);
        играть.setDisable(true);
        вернуться.setDisable(true);
        последнийСпаунПэда = 0;
        луп.start();
        Platform.runLater(() -> {
            основнаяПанель.setFocusTraversable(true);
            основнаяПанель.requestFocus();
        });
    }

    @FXML
    private void вернуться(ActionEvent e) {
        ГлавныйКласс.switchSceneWithAlertCatch(e, "Choice.fxml", "Ой, ошибка ", null, "Попробуй ещё раз!");
    }
}