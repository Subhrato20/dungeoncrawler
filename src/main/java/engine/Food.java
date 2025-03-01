package engine;

import java.awt.*;
import java.util.Random;

import tiles.TileType;

public class Food {
	private Point location;
	private boolean collected;
	private Random random = new Random();

	public Food(GameEngine gameEngine, int maxWidth, int maxHeight) {
		this.location = generateAtRandomOnlyPassablePlace(gameEngine, maxWidth, maxHeight);
	}

	private Point generateAtRandomOnlyPassablePlace(GameEngine gameEngine, int maxWidth, int maxHeight) {
		int x, y;
		do {
			x = random.nextInt(maxWidth);
			y = random.nextInt(maxHeight);
		} while (gameEngine.getTileFromCoordinates(x, y) != TileType.PASSABLE
				|| gameEngine.getTileFromCoordinates(x, y) == TileType.PLAYER);
		return new Point(x, y);
	}

	public Point getLocation() {
		return location;
	}

	public boolean isCollected() {
		return collected;
	}

	public void collect() {
		collected = true;
	}
}
