package engine;

import java.awt.*;
import java.util.Random;

public class Food {
	private Point location;
	private boolean collected;
	private Random random;

	public Food(GameEngine gameEngine, int maxWidth, int maxHeight) {
		this(gameEngine, maxWidth, maxHeight, new Random());
	}

	public Food(GameEngine gameEngine, int maxWidth, int maxHeight, Random random) {
		this.random = random;
		this.location = generateAtRandomPassablePlace(gameEngine, maxWidth, maxHeight);
	}

	private Point generateAtRandomPassablePlace(GameEngine gameEngine, int maxWidth, int maxHeight) {
		int x = random.nextInt(maxWidth);
		int y = random.nextInt(maxHeight);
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
