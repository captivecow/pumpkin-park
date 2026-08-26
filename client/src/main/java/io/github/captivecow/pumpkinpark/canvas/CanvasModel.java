package io.github.captivecow.pumpkinpark.canvas;

import io.github.captivecow.pumpkinpark.input.KeyModel;
import javafx.scene.input.KeyCode;

public class CanvasModel {

	private final KeyModel keyModel;
	private double x = 0;
	private double y = 0;
	private double veloX = 1;
	private double veloY = 1;
	private final double VIRTUAL_SCREEN_WIDTH = 800 / 6;
	private final double VIRTUAL_SCREEN_HEIGHT = 600 / 6;
	private final double DISPLAY_WIDTH = 16;
	private final double DISPLAY_HEIGHT = 24;
	private final double SPEED = 40;

	public CanvasModel(KeyModel keyModel) {
		this.keyModel = keyModel;
	}

	public void update(Double delta) {

		veloX = 0;
		veloY = 0;

		if (keyModel.isPressed(KeyCode.D)) {
			veloX = 1;
		}
		if (keyModel.isPressed(KeyCode.A)) {
			veloX = -1;
		}
		if (keyModel.isPressed(KeyCode.W)) {
			veloY = -1;
		}
		if (keyModel.isPressed(KeyCode.S)) {
			veloY = 1;
		}

		if (x >= VIRTUAL_SCREEN_WIDTH - DISPLAY_WIDTH && veloX > 0) {
			veloX = 0;
		}
		if (x <= 0 && veloX < 0) {
			veloX = 0;
		}
		if (y >= VIRTUAL_SCREEN_HEIGHT - DISPLAY_HEIGHT && veloY > 0) {
			veloY = 0;
		}
		if (y <= 0 && veloY < 0) {
			veloY = 0;
		}

		double length = Math.sqrt(veloX * veloX + veloY * veloY);
		if (length > 0) {
			veloX /= length;
			veloY /= length;
		}
		x += (SPEED * delta * veloX);
		y += (SPEED * delta * veloY);

		if (x > VIRTUAL_SCREEN_WIDTH - DISPLAY_WIDTH) {
			x = VIRTUAL_SCREEN_WIDTH - DISPLAY_WIDTH;
		}
		if (x < 0) {
			x = 0;
		}
		if (y > VIRTUAL_SCREEN_HEIGHT - DISPLAY_HEIGHT) {
			y = VIRTUAL_SCREEN_HEIGHT - DISPLAY_HEIGHT;
		}
		if (y < 0) {
			y = 0;
		}
	}

	public double getX() {
		return x;
	}

	public double getY() {
		return y;
	}
}
