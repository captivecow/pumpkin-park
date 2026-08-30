package io.github.captivecow.pumpkinpark.game;

import io.github.captivecow.pumpkinpark.entity.Player;
import io.github.captivecow.pumpkinpark.tiled.TiledMap;

public class GameState {

	private final Player player;

	public GameState() {
		player = new Player();
	}

	public void update(double delta) {
		player.checkVelocity();
		player.updatePosition(delta);
		player.checkBounds(800, 600);
	}

	public Player getPlayer() {
		return player;
	}
}
