package engine;

import tiles.TileType;

public class PlayerMovement {

	private final GameEngine gameEngine;

	public PlayerMovement(GameEngine gameEngine) {
		this.gameEngine = gameEngine;
	}

	public void moveLeft() {
		move(-1, 0);
	}

	public void moveRight() {
		move(1, 0);
	}

	public void moveUp() {
		move(0, -1);
	}

	public void moveDown() {
		move(0, 1);
	}

	private void move(int deltaX, int deltaY) {
		int currentX = gameEngine.getPlayerXCoordinate();
		int currentY = gameEngine.getPlayerYCoordinate();
		int gameLevel = gameEngine.getGameLevel();

		int[] adjustedCoordinates = adjustDataCoordinates(deltaX, deltaY, currentX, currentY, gameLevel);
		if (adjustedCoordinates == null) {
			return;
		}

		int newX = adjustedCoordinates[0];
		int newY = adjustedCoordinates[1];

		if (gameLevel > 2 && isTileBlocked(newX, newY)) {
			return;
		}

		gameEngine.setPlayer(newX, newY);
	}

	private int[] adjustDataCoordinates(int deltaX, int deltaY, int currentX, int currentY, int gameLevel) {
		int newX = currentX + deltaX;
		int newY = currentY + deltaY;

		if (deltaX != 0) {
			newX = adjustHorizontalCoordinate(newX, gameLevel);
			if (newX == -1) {
				return null;
			}
		} else {
			newY = adjustVerticalCoordinate(newY, gameLevel);
			if (newY == -1) {
				return null;
			}
		}

		return new int[] { newX, newY };
	}

	private int adjustHorizontalCoordinate(int newX, int gameLevel) {
		int horizontalDim = gameEngine.getLevelHorizontalDimension();
		return adjustCoordinate(newX, horizontalDim, gameLevel);
	}

	private int adjustVerticalCoordinate(int newY, int gameLevel) {
		int verticalDim = gameEngine.getLevelVerticalDimension();
		return adjustCoordinate(newY, verticalDim, gameLevel);
	}

	private int adjustCoordinate(int newCoord, int dimension, int gameLevel) {
		if (newCoord < 0 || newCoord >= dimension) {
			return (gameLevel <= 2) ? wrapAround(newCoord, dimension) : -1;
		}
		return newCoord;
	}

	private int wrapAround(int coord, int dimension) {
		return (coord < 0) ? dimension - 1 : 0;
	}

	private boolean isTileBlocked(int x, int y) {
		return gameEngine.getTileFromCoordinates(x, y) == TileType.NOT_PASSABLE;
	}
}