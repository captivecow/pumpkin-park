package io.github.captivecow.pumpkinpark.canvas;

import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;

import java.util.Objects;

public class CanvasView {

	private final double CANVAS_SCALE = 6.0;
	private final Canvas canvas;
	private final GraphicsContext gc;
	private Image sprite;

	public CanvasView() {
		canvas = new Canvas(800, 600);
		gc = canvas.getGraphicsContext2D();
		gc.setImageSmoothing(false);
	}

	public void loadImage() {
		sprite = new Image(Objects.requireNonNull(getClass().getResourceAsStream("/player.png")));
	}

	public Canvas getCanvas() {
		return canvas;
	}

	public void render(CanvasModel model) {
		gc.clearRect(0, 0, canvas.getWidth(), canvas.getHeight());
		gc.save();
		gc.scale(CANVAS_SCALE, CANVAS_SCALE);
		gc.drawImage(sprite, model.getX(), model.getY(), 16, 24);
		gc.restore();
	}
}
