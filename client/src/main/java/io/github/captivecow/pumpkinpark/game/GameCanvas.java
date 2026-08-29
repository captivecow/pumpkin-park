package io.github.captivecow.pumpkinpark.game;

import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;

import java.util.Objects;

public class GameCanvas {

	private final int CANVAS_SCALE = 6;
	private final Canvas canvas;
	private final GraphicsContext gc;
	private Image sprite;

	public GameCanvas() {
		canvas = new Canvas(800, 600);
		gc = canvas.getGraphicsContext2D();
		gc.setImageSmoothing(false);
	}

	public void loadImage() {
		sprite = new Image(Objects.requireNonNull(getClass().getResourceAsStream("/player.png")));
	}

	public void render(GameState gameState) {
		gc.clearRect(0, 0, canvas.getWidth(), canvas.getHeight());
		gc.save();
		gc.scale(CANVAS_SCALE, CANVAS_SCALE);
		gameState.getPlayer().render(gc, sprite);
		gc.restore();
	}

	public Canvas getCanvas() {
		return canvas;
	}
}
