package io.github.captivecow.pumpkinpark.canvas;

public class CanvasModel {

	private double x = 0;
	private double y = 0;
	private double veloX = 1;
	private double veloY = 1;
	private final double VIRTUAL_SCREEN_WIDTH = 800 / 6;
	private final double VIRTUAL_SCREEN_HEIGHT = 600 / 6;
	private final double DISPLAY_WIDTH = 16;
	private final double DISPLAY_HEIGHT = 24;
	private final double SPEED = 40;

	public void update(Double delta) {
		double length = Math.sqrt(veloX * veloX + veloY * veloY);
		if (length > 0) {
			veloX /= length;
			veloY /= length;
		}
		x += (SPEED * delta * veloX);
		y += (SPEED * delta * veloY);

		if (x > VIRTUAL_SCREEN_WIDTH - DISPLAY_WIDTH) {
			veloX *= -1;
			x = VIRTUAL_SCREEN_WIDTH - DISPLAY_WIDTH;
		}
		if (x < 0) {
			veloX *= -1;
			x = 0;
		}
		if (y > VIRTUAL_SCREEN_HEIGHT - DISPLAY_HEIGHT) {
			veloY *= -1;
			y = VIRTUAL_SCREEN_HEIGHT - DISPLAY_HEIGHT;
		}
		if (y < 0) {
			veloY *= -1;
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
