package io.github.captivecow.pumpkinpark.game;

import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.github.captivecow.pumpkinpark.tiled.TiledLayer;
import io.github.captivecow.pumpkinpark.tiled.TiledMap;
import io.github.captivecow.pumpkinpark.tiled.Tileset;
import javafx.geometry.Rectangle2D;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

public class GameCanvas {

	private final int CANVAS_SCALE = 6;
	private final Canvas canvas;
	private final GraphicsContext gc;
	private Image sprite;
	private Image tilesetImage;
	private Map<Integer, Rectangle2D> tiles = new HashMap<>();
	private TiledMap tiledMap;

	public GameCanvas() {
		canvas = new Canvas(800, 600);
		gc = canvas.getGraphicsContext2D();
		gc.setImageSmoothing(false);
	}

	public void loadAssets() {
		sprite = new Image(Objects.requireNonNull(getClass().getResourceAsStream("/player.png")));
		ObjectMapper mapper = new ObjectMapper();
		mapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
		try {
			tiledMap = mapper.readValue(
					getClass().getResourceAsStream("/tilemap.tmj"),
					TiledMap.class
			);
			Tileset tileset = tiledMap.tilesets.getFirst();
			tilesetImage = new Image(Objects.requireNonNull(getClass().getResourceAsStream(
					"/" + tileset.image
			)));
			for(int id = 0; id<tileset.tilecount; id++){
				int gid = tileset.firstgid + id;
				int col = id % tileset.columns;
				int row = id / tileset.columns;
				double x = tileset.margin + col * (tileset.tilewidth + tileset.spacing);
				double y = tileset.margin + row * (tileset.tileheight + tileset.spacing);
				tiles.put(gid, new Rectangle2D(x, y, tileset.tilewidth, tileset.tileheight));
			}
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

	public void render(GameState gameState) {
		gc.clearRect(0, 0, canvas.getWidth(), canvas.getHeight());
		gc.save();
		gc.scale(CANVAS_SCALE, CANVAS_SCALE);
		for(TiledLayer layer : tiledMap.layers){
			for(int i = 0; i<layer.data.length; i++){
				int tileId = layer.data[i];
				if (tileId == 0) continue;
				int col = i % layer.width;
				int row = i / layer.width;
				double destX = col * tiledMap.tilewidth;
				double destY = row * tiledMap.tileheight;
				Rectangle2D src = tiles.get(tileId);
				gc.drawImage(
						tilesetImage,
						src.getMinX(), src.getMinY(), src.getWidth(), src.getHeight(),
						destX, destY, tiledMap.tilewidth, tiledMap.tileheight
				);
			}
		}
		gameState.getPlayer().render(gc, sprite);
		gc.restore();
	}

	public Canvas getCanvas() {
		return canvas;
	}
}
