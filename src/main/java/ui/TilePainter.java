package ui;

import java.awt.*;

import engine.Food;
import engine.GameEngine;
import engine.GameEngine.GrowthDirection;
import tiles.TileType;
import values.TileColorMap;

public class TilePainter {

	private static void growthDirectionIndex(Graphics graphics, int x, int y, int tileWidth, int tileHeight,
			int playerLength, GrowthDirection growthDirection) {
		if (growthDirection == GrowthDirection.HORIZONTAL) {
			int width = tileWidth * playerLength;
			int xPos = x * tileWidth - (width - tileWidth) / 2;
			graphics.fillRect(xPos, y * tileHeight, width, tileHeight);
		} else if (growthDirection == GrowthDirection.VERTICAL) {
			int height = tileHeight * playerLength;
			int yPos = y * tileHeight - (height - tileHeight) / 2;
			graphics.fillRect(x * tileWidth, yPos, tileWidth, height);
		}
	}

	void paintTiles(Graphics graphics, GameEngine game, int tileWidth, int tileHeight) {
		for (int x = 0; x < game.getLevelHorizontalDimension(); x++) {
			for (int y = 0; y < game.getLevelVerticalDimension(); y++) {
				TileType tileType = game.getTileFromCoordinates(x, y);
				paintTile(graphics, tileWidth, tileHeight, x, y, tileType);
			}
		}
	}

	void paintPlayer(Graphics graphics, GameEngine gameEngine, int x, int y, int tileWidth, int tileHeight,
			TileType tileType, int playerLength) {
		handleTile(graphics, tileType);
		if (playerLength <= 1) {
			graphics.fillRect(x * tileWidth, y * tileHeight, tileWidth, tileHeight);
			return;
		}

		GrowthDirection growthDirection = gameEngine.getGrowthDirection();

		growthDirectionIndex(graphics, x, y, tileWidth, tileHeight, playerLength, growthDirection);
	}

	private void paintTile(Graphics graphics, int tileWidth, int tileHeight, int x, int y, TileType tileType) {
		handleTile(graphics, tileType);
		graphics.fillRect(x * tileWidth, y * tileHeight, tileWidth, tileHeight);
	}

	private void handleTile(Graphics graphics, TileType tileType) {
		graphics.setColor(TileColorMap.get(tileType));
	}

	public void paintFood(Graphics graphics, Food food, int tileWidth, int tileHeight, TileType tileType) {
		if (food != null && !food.isCollected()) {
			graphics.setColor(TileColorMap.get(tileType));
			graphics.fillOval(food.getLocation().x * tileWidth, food.getLocation().y * tileHeight, tileWidth,
					tileHeight);
		}
	}
}