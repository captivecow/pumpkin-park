package io.github.captivecow.pumpkinpark.input;

import javafx.scene.input.KeyCode;

import java.util.HashSet;
import java.util.Set;

public class KeyModel {
	private final Set<KeyCode> activeKeys = new HashSet<>();

	public void addKey(KeyCode keyCode) {
		activeKeys.add(keyCode);
	}

	public void removedKey(KeyCode keyCode) {
		activeKeys.remove(keyCode);
	}

	public boolean isPressed(KeyCode keyCode) {
		return activeKeys.contains(keyCode);
	}
}
