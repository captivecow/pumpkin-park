package io.github.captivecow.pumpkinpark.entity;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;

public interface Renderable {
	void render(GraphicsContext gc, Image sprite);
}
