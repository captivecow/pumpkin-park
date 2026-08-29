package io.github.captivecow.pumpkinpark.input;

import io.github.captivecow.pumpkinpark.entity.AbstractEntity;
import javafx.scene.Scene;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;

import java.util.HashSet;
import java.util.Set;

public class InputHandler {

	private final AbstractEntity player;
	private final Set<KeyCode> activeKeys = new HashSet<>();

	public InputHandler(AbstractEntity entity) {
		player = entity;
	}

	public void registerScene(Scene scene) {
		scene.addEventFilter(KeyEvent.KEY_PRESSED, event -> {
			addKey(event.getCode());
		});
		scene.addEventFilter(KeyEvent.KEY_RELEASED, event -> {
			removeKey(event.getCode());
		});
	}

	private void addKey(KeyCode keyCode) {
		activeKeys.add(keyCode);
	}

	private void removeKey(KeyCode keyCode) {
		activeKeys.remove(keyCode);
	}

	private boolean isPressed(KeyCode keyCode) {
		return activeKeys.contains(keyCode);
	}

	public void processInput() {
		int vx = 0;
		int vy = 0;

		if (isPressed(KeyCode.D)) {
			vx = 1;
		}
		if (isPressed(KeyCode.A)) {
			vx = -1;
		}
		if (isPressed(KeyCode.W)) {
			vy = -1;
		}
		if (isPressed(KeyCode.S)) {
			vy = 1;
		}
		player.setVelocity(vx, vy);
	}
}
