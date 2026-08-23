package io.github.captivecow.pumpkinpark;

import javafx.application.Application;
import javafx.stage.Stage;

public class PumpkinPark extends Application {

    @Override
    public void start(Stage stage) {
        GameModel gameModel = new GameModel();
        GameController gameController = new GameController(gameModel);
        GameView gameView = new GameView(gameController, gameModel);
        gameView.createView();

        stage.setTitle("Pumpkin Park");
        stage.setScene(gameView.getScene());
        stage.setResizable(false);
        stage.show();

        gameController.start();
    }
}
