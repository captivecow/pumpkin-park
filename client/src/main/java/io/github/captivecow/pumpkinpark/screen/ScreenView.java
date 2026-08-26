package io.github.captivecow.pumpkinpark.screen;

import io.github.captivecow.pumpkinpark.canvas.CanvasView;
import javafx.scene.Scene;
import javafx.scene.layout.StackPane;

public class ScreenView {

	private final StackPane rootPane;
	private final Scene scene;

	public ScreenView() {
		rootPane = new StackPane();
		scene = new Scene(rootPane);
	}

	public Scene createAndReturnScene(CanvasView canvasView) {
		rootPane.getChildren().add(canvasView.getCanvas());
		return scene;
	}

	public StackPane getRootPane() {
		return rootPane;
	}
}
