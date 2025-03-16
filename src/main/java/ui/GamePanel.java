package ui;

import java.awt.*;

import engine.GameEngine;
import tiles.TileType;

public class GamePanel extends Panel {

	private static final long serialVersionUID = 1L;
	private final GameEngine gameEngine;
	private final TilePainter tilePainter;
	private Image dbImage;
	private int tileWidth;
	private int tileHeight;

	public GamePanel(GameEngine gameEngine, TilePainter tilePainter) {
		this.gameEngine = gameEngine;
		this.tilePainter = tilePainter;
		repaint();
	}

	public void init() {
		tileWidth = this.getWidth() / gameEngine.getLevelHorizontalDimension();
		tileHeight = this.getHeight() / gameEngine.getLevelVerticalDimension();
	}

	@Override
	public void paint(Graphics graphics) {
		super.paint(graphics);
		requestFocusInWindow();
		tilePainter.paintTiles(graphics, gameEngine, tileWidth, tileHeight);
		tilePainter.paintPlayer(graphics, gameEngine.getPlayerXCoordinate(), gameEngine.getPlayerYCoordinate(),
				tileWidth, tileHeight, TileType.PLAYER, gameEngine.getPlayerLength());
		tilePainter.paintFood(graphics, gameEngine.getFood(), tileWidth, tileHeight, TileType.FOOD);

		previewScoreUI(graphics);
		previewLevelUI(graphics);
	}

	private void previewLevelUI(Graphics graphics) {
		graphics.setFont(new Font("Arial", Font.BOLD, 20));
		graphics.setColor(Color.WHITE);
		graphics.drawString("Level: " + gameEngine.getGameLevel(), 20, 50);
	}

	private void previewScoreUI(Graphics graphics) {
		graphics.setFont(new Font("Arial", Font.BOLD, 20));
		graphics.setColor(Color.WHITE);
		graphics.drawString("Score: " + gameEngine.getEatCount(), 20, 30);
	}

	@Override
	public void update(Graphics graphics) {
		if (dbImage == null) {
			dbImage = createImage(getWidth(), getHeight());
		}
		Graphics dbg = dbImage.getGraphics();
		dbg.setColor(getBackground());
		dbg.fillRect(0, 0, getWidth(), getHeight());
		dbg.setColor(getForeground());
		paint(dbg);
		graphics.drawImage(dbImage, 0, 0, this);
	}

	@Override
	public boolean keyDown(Event evt, int key) {
		if (key == Event.LEFT) {
			gameEngine.keyLeft();
		} else if (key == Event.RIGHT) {
			gameEngine.keyRight();
		} else if (key == Event.UP) {
			gameEngine.keyUp();
		} else if (key == Event.DOWN) {
			gameEngine.keyDown();
		}

		return true;
	}
}
