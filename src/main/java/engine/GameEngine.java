package engine;

import java.awt.*;
import java.util.HashMap;
import java.util.Map;

import parser.LevelCreator;
import tiles.TileType;
import ui.GameFrame;

public class GameEngine {

	private final LevelCreator levelCreator;
	private final Map<Point, TileType> tiles = new HashMap<>();
	private final int level;
	private int eatCount = 0;
	private int gameLevel = 1;
	private boolean exit;
	private int levelHorizontalDimension;
	private int levelVerticalDimension;
	private Point player;
	private Food food;

	private PlayerMovement playerMovement;

	public GameEngine(LevelCreator levelCreator) {
		exit = false;
		level = gameLevel;
		this.levelCreator = levelCreator;
		this.levelCreator.createLevel(this, level);

		if (levelHorizontalDimension > 0 && levelVerticalDimension > 0) {
			spawnFood();
		}

		this.playerMovement = new PlayerMovement(this);
	}

	public void run(GameFrame gameFrame) {
		for (Component component : gameFrame.getComponents()) {
			component.repaint();
		}
	}

	public void addTile(int x, int y, TileType tileType) {
		if (tileType.equals(TileType.PLAYER)) {
			setPlayer(x, y);
			tiles.put(new Point(x, y), TileType.PASSABLE);
		} else {
			tiles.put(new Point(x, y), tileType);
		}
	}

	public int getLevelHorizontalDimension() {
		return levelHorizontalDimension;
	}

	public void setLevelHorizontalDimension(int levelHorizontalDimension) {
		this.levelHorizontalDimension = levelHorizontalDimension;
	}

	public int getLevelVerticalDimension() {
		return levelVerticalDimension;
	}

	public void setLevelVerticalDimension(int levelVerticalDimension) {
		this.levelVerticalDimension = levelVerticalDimension;
	}

	public TileType getTileFromCoordinates(int x, int y) {
		return tiles.get(new Point(x, y));
	}

	public void setPlayer(int x, int y) {
		this.player = new Point(x, y);
	}

	public int getPlayerXCoordinate() {
		return player == null ? 0 : (int) player.getX();
	}

	public int getPlayerYCoordinate() {
		return player == null ? 0 : (int) player.getY();
	}

	public void keyLeft() {
		playerMovement.moveLeft();
		detectCollision();
	}

	public void keyRight() {
		playerMovement.moveRight();
		detectCollision();
	}

	public void keyUp() {
		playerMovement.moveUp();
		detectCollision();
	}

	public void keyDown() {
		playerMovement.moveDown();
		detectCollision();
	}

	public boolean isExit() {
		return exit;
	}

	public void setExit(boolean exit) {
		this.exit = exit;
	}

	public void spawnFood() {
		this.food = new Food(this, levelHorizontalDimension, levelVerticalDimension);
	}

	public Food getFood() {
		return food;
	}

	public void setFood(Food food) {
		this.food = food;
	}

	public void detectCollision() {
		if (food == null)
			return;

		int foodX = food.getLocation().x;
		int foodY = food.getLocation().y;
		int playerX = getPlayerXCoordinate();
		int playerY = getPlayerYCoordinate();
		int playerLength = getPlayerLength();
		int leftX = playerX - (playerLength / 2);
		int rightX = leftX + playerLength - 1;

		if (foodY == playerY && foodX >= leftX && foodX <= rightX) {
			food.collect();
			eatCount++;
			incrementGameLevel();
			this.food = new Food(this, getLevelHorizontalDimension(), getLevelVerticalDimension());
		}
	}

	private void incrementGameLevel() {
		if (eatCount >= 30) {
			gameLevel++;
			eatCount = 0;
			spawnFood();
		}
	}

	public int getEatCount() {
		return eatCount;
	}

	public int getGameLevel() {
		return gameLevel;
	}

	public int getPlayerLength() {
		return 1 + eatCount;
	}
}
