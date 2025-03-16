package engine;

import tiles.TileType;

public class PlayerMovement {

	private final GameEngine gameEngine;

	public PlayerMovement(GameEngine gameEngine) {
		this.gameEngine = gameEngine;
	}

	public void moveLeft() {
		int currentX = gameEngine.getPlayerXCoordinate();
		int currentY = gameEngine.getPlayerYCoordinate();
		int newX = currentX - 1;
		if (newX < 0) {
			if (gameEngine.getGameLevel() <= 2) {
				newX = gameEngine.getLevelHorizontalDimension() - 1;
			} else {
				return;
			}
		}

		if (gameEngine.getGameLevel() > 2) {
			TileType tile = gameEngine.getTileFromCoordinates(newX, currentY);
			if (tile == TileType.NOT_PASSABLE) {
				return;
			}
		}

		gameEngine.setPlayer(newX, currentY);
	}

	public void moveRight() {
		int currentX = gameEngine.getPlayerXCoordinate();
		int currentY = gameEngine.getPlayerYCoordinate();
		int newX = currentX + 1;
		if (newX >= gameEngine.getLevelHorizontalDimension()) {
			if (gameEngine.getGameLevel() <= 2) {
				newX = 0;
			} else {
				return;
			}
		}

		if (gameEngine.getGameLevel() > 2) {
			TileType tile = gameEngine.getTileFromCoordinates(newX, currentY);
			if (tile == TileType.NOT_PASSABLE) {
				return;
			}
		}

		gameEngine.setPlayer(newX, currentY);
	}

	public void moveUp() {
		int currentX = gameEngine.getPlayerXCoordinate();
		int currentY = gameEngine.getPlayerYCoordinate();
		int newY = currentY - 1;

		if (newY < 0) {
			if (gameEngine.getGameLevel() <= 2) {
				newY = gameEngine.getLevelVerticalDimension() - 1;
			} else {
				return;
			}
		}

		if (gameEngine.getGameLevel() > 2) {
			TileType tile = gameEngine.getTileFromCoordinates(currentX, newY);
			if (tile == TileType.NOT_PASSABLE) {
				return;
			}
		}

		gameEngine.setPlayer(currentX, newY);
	}

	public void moveDown() {
		int currentX = gameEngine.getPlayerXCoordinate();
		int currentY = gameEngine.getPlayerYCoordinate();
		int newY = currentY + 1;

		if (newY >= gameEngine.getLevelVerticalDimension()) {
			if (gameEngine.getGameLevel() <= 2) {
				newY = 0;
			} else {
				return;
			}
		}

		if (gameEngine.getGameLevel() > 2) {
			TileType tile = gameEngine.getTileFromCoordinates(currentX, newY);
			if (tile == TileType.NOT_PASSABLE) {
				return;
			}
		}

		gameEngine.setPlayer(currentX, newY);
	}
}