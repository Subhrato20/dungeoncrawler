package engine;

import java.awt.*;
import java.util.Random;

import tiles.TileType;

public class Food {
	private Point location;
	private boolean collected;

	public Food(GameEngine gameEngine, int maxWidth, int maxHeight) {
		this.location = generateAtRandomPassablePlace(gameEngine, maxWidth, maxHeight);
	}

	private Point generateAtRandomPassablePlace(GameEngine gameEngine, int maxWidth, int maxHeight) {
		Random random = new Random();
		int x, y;

		do {
			x = random.nextInt(maxWidth);
			y = random.nextInt(maxHeight);
		} while (gameEngine.getTileFromCoordinates(x, y) != TileType.PASSABLE);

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
