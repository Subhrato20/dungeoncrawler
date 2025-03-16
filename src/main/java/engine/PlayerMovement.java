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

		// If out of bounds on the left:
		if (newX < 0) {
			// Wrap if level <= 2
			if (gameEngine.getGameLevel() <= 2) {
				newX = gameEngine.getLevelHorizontalDimension() - 1;
			} else {
				// If level > 2, can't move beyond boundary
				return;
			}
		}

		// If level > 2, check whether the tile is passable
		if (gameEngine.getGameLevel() > 2) {
			TileType tile = gameEngine.getTileFromCoordinates(newX, currentY);
			if (tile == TileType.NOT_PASSABLE) {
				// Don't move if it's a wall or blocked
				return;
			}
		}

		gameEngine.setPlayer(newX, currentY);
	}

	public void moveRight() {
		int currentX = gameEngine.getPlayerXCoordinate();
		int currentY = gameEngine.getPlayerYCoordinate();
		int newX = currentX + 1;

		// If out of bounds on the right:
		if (newX >= gameEngine.getLevelHorizontalDimension()) {
			if (gameEngine.getGameLevel() <= 2) {
				newX = 0; // wrap around
			} else {
				return; // blocked if level > 2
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

		// If out of bounds on top:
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

		// If out of bounds on bottom:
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
