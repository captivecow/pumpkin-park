package io.github.captivecow.pumpkinpark;

import io.github.captivecow.pumpkinpark.canvas.CanvasController;
import io.github.captivecow.pumpkinpark.canvas.CanvasModel;
import io.github.captivecow.pumpkinpark.canvas.CanvasView;
import io.github.captivecow.pumpkinpark.screen.ScreenView;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class PumpkinPark extends Application {

	@Override
	public void start(Stage stage) {
		CanvasModel canvasModel = new CanvasModel();
		CanvasView canvasView = new CanvasView();
		canvasView.loadImage();
		CanvasController canvasController = new CanvasController(canvasModel, canvasView);

		ScreenView screen = new ScreenView();
		Scene scene = screen.createAndReturnScene(canvasView);
		stage.setTitle("Pumpkin Park");
		stage.setScene(scene);
		stage.setResizable(false);
		stage.show();

		canvasController.start();
	}
}
