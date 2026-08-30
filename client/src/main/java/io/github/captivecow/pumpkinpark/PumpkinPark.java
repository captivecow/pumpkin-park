package io.github.captivecow.pumpkinpark;

import io.github.captivecow.pumpkinpark.game.DeltaTimer;
import io.github.captivecow.pumpkinpark.game.GameCanvas;
import io.github.captivecow.pumpkinpark.game.GameState;
import io.github.captivecow.pumpkinpark.input.InputHandler;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

public class PumpkinPark extends Application {

	private final Scene scene;
	private final StackPane rootPane;

	public PumpkinPark() {
		rootPane = new StackPane();
		scene = new Scene(rootPane);
	}

	@Override
	public void start(Stage stage) {
		GameCanvas gameCanvas = new GameCanvas();
		gameCanvas.loadAssets();
		rootPane.getChildren().add(gameCanvas.getCanvas());
		GameState gameState = new GameState();
		InputHandler inputHandler = new InputHandler(gameState.getPlayer());
		inputHandler.registerScene(scene);
		DeltaTimer deltaTimer = new DeltaTimer(gameState, gameCanvas, inputHandler);

		stage.setTitle("Pumpkin Park");
		stage.setScene(scene);
		stage.setResizable(false);
		stage.show();

		deltaTimer.start();
	}
}
