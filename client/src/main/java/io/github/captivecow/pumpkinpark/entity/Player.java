package io.github.captivecow.pumpkinpark.entity;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;

public class Player extends AbstractEntity implements Collideable {

	private final double VIRTUAL_SCREEN_WIDTH = 800 / 6;
	private final double VIRTUAL_SCREEN_HEIGHT = 600 / 6;
	private final double DISPLAY_WIDTH = 16;
	private final double DISPLAY_HEIGHT = 24;

	public Player() {
		x = 0;
		y = 0;
		vx = 0;
		vy = 0;
	}

	@Override
	public void updatePosition(double deltaTime) {
		double length = Math.sqrt(vx * vx + vy * vy);
		if (length > 0) {
			vx = (vx / length);
			vy = (vy / length);
		}
		x += (SPEED * deltaTime * vx);
		y += (SPEED * deltaTime * vy);
	}

	@Override
	public void render(GraphicsContext gc, Image sprite) {
		gc.drawImage(sprite, x, y, 16, 24);
	}

	@Override
	public void checkVelocity() {
		if (x >= VIRTUAL_SCREEN_WIDTH - DISPLAY_WIDTH && vx > 0) {
			vx = 0;
		}
		if (x <= 0 && vx < 0) {
			vx = 0;
		}
		if (y >= VIRTUAL_SCREEN_HEIGHT - DISPLAY_HEIGHT && vy > 0) {
			vy = 0;
		}
		if (y <= 0 && vy < 0) {
			vy = 0;
		}
	}

	@Override
	public void checkBounds(int screenX, int screenY) {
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
}
