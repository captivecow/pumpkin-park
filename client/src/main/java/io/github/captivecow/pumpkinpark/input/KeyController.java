package io.github.captivecow.pumpkinpark.input;

import javafx.scene.Scene;
import javafx.scene.input.KeyEvent;

public class KeyController {

	private final KeyModel keyModel;

	public KeyController(KeyModel keyModel) {
		this.keyModel = keyModel;
	}

	public void registerScene(Scene scene) {
		scene.addEventFilter(KeyEvent.KEY_PRESSED, event -> {
			keyModel.addKey(event.getCode());
		});
		scene.addEventFilter(KeyEvent.KEY_RELEASED, event -> {
			keyModel.removedKey(event.getCode());
		});
	}
}
