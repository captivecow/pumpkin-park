package io.github.captivecow.pumpkinpark.game;

import io.github.captivecow.pumpkinpark.input.InputHandler;
import javafx.animation.AnimationTimer;

public class DeltaTimer extends AnimationTimer {

	private final GameState gameState;
	private final GameCanvas gameCanvas;
	private final InputHandler inputHandler;
	private final int TARGET_FPS = 60;
	private final double TARGET_FRAME_TIME = 1.0 / TARGET_FPS;
	private final double MAX_FRAME_TIME = TARGET_FRAME_TIME * 2;
	private long lastUpdate = 0;

	public DeltaTimer(GameState gameState, GameCanvas gameCanvas, InputHandler inputHandler) {
		this.gameState = gameState;
		this.gameCanvas = gameCanvas;
		this.inputHandler = inputHandler;
	}

	@Override
	public void handle(long now) {
		if (lastUpdate == 0) {
			lastUpdate = now;
			return;
		}

		double rawDelta = (now - lastUpdate) / 1_000_000_000.0;
		lastUpdate = now;

		double delta = Math.min(rawDelta, MAX_FRAME_TIME);

		if (delta == MAX_FRAME_TIME) {
			System.out.println("bigger frame");
		}

		inputHandler.processInput();
		gameState.update(delta);
		gameCanvas.render(gameState);
	}
}
