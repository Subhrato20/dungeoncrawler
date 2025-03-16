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
		int newX = currentX + deltaX;
		int newY = currentY + deltaY;

		boolean isHorizontal = deltaX != 0;
		boolean isVertical = deltaY != 0;

		if (isHorizontal) {
			int horizontalDim = gameEngine.getLevelHorizontalDimension();
			if (newX < 0 || newX >= horizontalDim) {
				if (gameEngine.getGameLevel() <= 2) {
					newX = (newX < 0) ? horizontalDim - 1 : 0;
				} else {
					return;
				}
			}
		}

		if (isVertical) {
			int verticalDim = gameEngine.getLevelVerticalDimension();
			if (newY < 0 || newY >= verticalDim) {
				if (gameEngine.getGameLevel() <= 2) {
					newY = (newY < 0) ? verticalDim - 1 : 0;
				} else {
					return;
				}
			}
		}

		if (gameEngine.getGameLevel() > 2) {
			TileType tile = gameEngine.getTileFromCoordinates(newX, newY);
			if (tile == TileType.NOT_PASSABLE) {
				return;
			}
		}

		gameEngine.setPlayer(newX, newY);
	}
}