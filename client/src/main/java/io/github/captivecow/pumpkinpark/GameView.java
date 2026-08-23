package io.github.captivecow.pumpkinpark;

import javafx.application.Platform;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.layout.StackPane;

public class GameView implements GameObserver {

    private final Scene scene;
    private final StackPane rootPane;
    private final Canvas canvas;
    private final GraphicsContext gc;
    private final GameController gameController;

    public GameView(GameController gameController, GameModel gameModel){
        rootPane = new StackPane();
        canvas = new Canvas(800, 600);
        gc = canvas.getGraphicsContext2D();
        scene = new Scene(rootPane, 800, 600);
        this.gameController = gameController;
        gameModel.addObserver(this);
    }

    public void createView(){
        rootPane.getChildren().add(canvas);
    }

    public Scene getScene(){
        return scene;
    }

    @Override
    public void render() {
        System.out.println("Hello from view render");
    }
}
