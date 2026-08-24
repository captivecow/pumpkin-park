package io.github.captivecow.pumpkinpark.canvas;

import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;

public class CanvasView {

	private final Canvas canvas;
	private final GraphicsContext gc;

	public CanvasView() {
		canvas = new Canvas(800, 600);
		gc = canvas.getGraphicsContext2D();
	}

	public Canvas getCanvas() {
		return canvas;
	}

	public void render(CanvasModel model) {
		System.out.println("Render model");
	}
}
