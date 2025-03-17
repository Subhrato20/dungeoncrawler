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
	private final PlayerMovement playerMovement;
	private int minTimeBetweenMovesMs = 500;
	private int eatCount = 0;
	private int gameLevel = 1;
	private boolean gameOver = false;
	private boolean victory = false;
	private boolean exit;
	private int levelHorizontalDimension;
	private int levelVerticalDimension;
	private Point player;
	private Food food;
	private GrowthDirection growthDirection = GrowthDirection.HORIZONTAL;
	private Direction currentDirection = Direction.NONE;
	private long lastMoveTime = 0;

	public GameEngine(LevelCreator levelCreator) {
		exit = false;
		this.levelCreator = levelCreator;
		this.levelCreator.createLevel(this, gameLevel);

		if (levelHorizontalDimension > 0 && levelVerticalDimension > 0) {
			spawnFood();
			placeObstacles();
		}

		this.playerMovement = new PlayerMovement(this);
	}

	public void run(GameFrame gameFrame) {
		if (!isExit()) {
			movePlayerContinuously();
			detectCollision();
			Component component = gameFrame.getComponents()[0];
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
		if (isGameOver()) {
			return;
		}
		currentDirection = Direction.LEFT;
		this.growthDirection = GrowthDirection.HORIZONTAL;
	}

	public void keyRight() {
		if (isGameOver()) {
			return;
		}
		currentDirection = Direction.RIGHT;
		growthDirection = GrowthDirection.HORIZONTAL;
	}

	public void keyUp() {
		if (isGameOver()) {
			return;
		}
		currentDirection = Direction.UP;
		growthDirection = GrowthDirection.VERTICAL;
	}

	public void keyDown() {
		if (isGameOver()) {
			return;
		}
		currentDirection = Direction.DOWN;
		growthDirection = GrowthDirection.VERTICAL;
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
		if (food != null) {
			int foodX = food.getLocation().x;
			int foodY = food.getLocation().y;
			int playerX = getPlayerXCoordinate();
			int playerY = getPlayerYCoordinate();
			int playerLength = getPlayerLength();

			growthCheck(playerX, playerLength, foodY, playerY, foodX);
		}

		introduceObstacle();
		victory();
	}

	private void victory() {
		if (gameLevel >= 5) {
			setVictory(true);
		}
	}

	private void introduceObstacle() {
		if (gameLevel >= 2) {
			int playerX = getPlayerXCoordinate();
			int playerY = getPlayerYCoordinate();
			if (tiles.containsKey(new Point(playerX, playerY))
					&& tiles.get(new Point(playerX, playerY)) == TileType.OBSTACLE) {
				setGameOver(true);
			}
		}
	}

	private void growthCheck(int playerX, int playerLength, int foodY, int playerY, int foodX) {
		if (growthDirection == GrowthDirection.HORIZONTAL) {
			growHorizontally(playerX, playerLength, foodY, playerY, foodX);
		} else if (growthDirection == GrowthDirection.VERTICAL) {
			growVertically(playerY, playerLength, foodX, playerX, foodY);
		}
	}

	private void growHorizontally(int playerX, int playerLength, int foodY, int playerY, int foodX) {
		int leftX = playerX - (playerLength / 2);
		int rightX = leftX + playerLength - 1;
		if (foodY == playerY && foodX >= leftX && foodX <= rightX) {
			food.collect();
			eatCount++;
			incrementGameLevel();
			this.food = new Food(this, getLevelHorizontalDimension(), getLevelVerticalDimension());
		}
	}

	private void growVertically(int playerY, int playerLength, int foodX, int playerX, int foodY) {
		int topY = playerY - (playerLength / 2);
		int bottomY = topY + playerLength - 1;
		if (foodX == playerX && foodY >= topY && foodY <= bottomY) {
			food.collect();
			eatCount++;
			incrementGameLevel();
			this.food = new Food(this, getLevelHorizontalDimension(), getLevelVerticalDimension());
		}
	}

	private void placeObstacles() {
		if (gameLevel >= 2) {
			Point obstacle1Location = new Point(5, 5);
			Point obstacle2Location = new Point(15, 3);
			if (obstacle1Location.x < levelHorizontalDimension && obstacle1Location.y < levelVerticalDimension
					&& !(obstacle1Location.x == getPlayerXCoordinate()
							&& obstacle1Location.y == getPlayerYCoordinate())) {
				tiles.put(obstacle1Location, TileType.OBSTACLE);
			}
			if (obstacle2Location.x < levelHorizontalDimension && obstacle2Location.y < levelVerticalDimension
					&& !(obstacle2Location.x == getPlayerXCoordinate()
							&& obstacle2Location.y == getPlayerYCoordinate())) {
				tiles.put(obstacle2Location, TileType.OBSTACLE);
			}
		}
	}

	private void incrementGameLevel() {
		if (eatCount >= 6) {
			gameLevel++;
			eatCount = 0;

			if (gameLevel >= 4) {
				minTimeBetweenMovesMs = 250;
			}

			spawnFood();
			placeObstacles();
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

	public boolean isGameOver() {
		return gameOver;
	}

	public void setGameOver(boolean gameOver) {
		this.gameOver = gameOver;
	}

	public boolean isVictory() {
		return victory;
	}

	public void setVictory(boolean victory) {
		this.victory = victory;
	}

	public GrowthDirection getGrowthDirection() {
		return growthDirection;
	}

	private void movePlayerContinuously() {
		long currentTime = System.currentTimeMillis();

		if (currentTime - lastMoveTime < minTimeBetweenMovesMs) {
			return;
		}

		lastMoveTime = currentTime;

		switch (currentDirection) {
		case LEFT:
			playerMovement.moveLeft();
			break;
		case RIGHT:
			playerMovement.moveRight();
			break;
		case UP:
			playerMovement.moveUp();
			break;
		case DOWN:
			playerMovement.moveDown();
			break;
		default:
			break;
		}
	}

	public int getMinTimeBetweenMovesMs() {
		return minTimeBetweenMovesMs;
	}

	public enum Direction {
		UP, DOWN, LEFT, RIGHT, NONE;
	}

	public enum GrowthDirection {
		HORIZONTAL, VERTICAL
	}
}
