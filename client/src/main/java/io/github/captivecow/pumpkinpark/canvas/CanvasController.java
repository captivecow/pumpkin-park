package io.github.captivecow.pumpkinpark.canvas;

import javafx.animation.AnimationTimer;

public class CanvasController extends AnimationTimer {

	private final int TARGET_FPS = 60;
	private final double TARGET_FRAME_TIME = 1.0 / TARGET_FPS;
	private final double MAX_FRAME_TIME = TARGET_FRAME_TIME * 2;
	private long lastUpdate = 0;

	private final CanvasModel model;
	private final CanvasView view;

	public CanvasController(CanvasModel model, CanvasView view) {
		this.model = model;
		this.view = view;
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

		model.update(delta);
		view.render(model);
	}
}
