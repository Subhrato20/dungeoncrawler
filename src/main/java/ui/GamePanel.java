package ui;

import java.awt.*;

import engine.GameEngine;
import tiles.TileType;

public class GamePanel extends Panel {

	private static final long serialVersionUID = 1L;
	private static final String FONT_NAME = "Arial";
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
		if (gameEngine.isGameOver()) {
			previewGameOverUI(graphics);

		} else if (gameEngine.isVictory()) {
			previewVictoryUI(graphics);
		} else {
			tilePainter.paintTiles(graphics, gameEngine, tileWidth, tileHeight);
			tilePainter.paintPlayer(graphics, gameEngine, gameEngine.getPlayerXCoordinate(),
					gameEngine.getPlayerYCoordinate(), tileWidth, tileHeight, TileType.PLAYER,
					gameEngine.getPlayerLength());
			tilePainter.paintFood(graphics, gameEngine.getFood(), tileWidth, tileHeight, TileType.FOOD);

			previewScoreUI(graphics);
			previewLevelUI(graphics);
		}
	}

	private void previewGameOverUI(Graphics graphics) {
		drawCenteredText(graphics, "Game Over");
	}

	private void previewVictoryUI(Graphics graphics) {
		drawCenteredText(graphics, "You Win!");
	}

	private void drawCenteredText(Graphics graphics, String text) {
		graphics.setColor(Color.RED);
		graphics.setFont(new Font(FONT_NAME, Font.BOLD, 48));
		FontMetrics fm = graphics.getFontMetrics();
		int textWidth = fm.stringWidth(text);
		int textHeight = fm.getHeight();
		int x = (getWidth() - textWidth) / 2;
		int y = (getHeight() - textHeight) / 2 + fm.getAscent();
		graphics.drawString(text, x, y);
	}

	private void previewLevelUI(Graphics graphics) {
		graphics.setFont(new Font(FONT_NAME, Font.BOLD, 20));
		graphics.setColor(Color.WHITE);
		graphics.drawString("Level: " + gameEngine.getGameLevel(), 20, 50);
	}

	private void previewScoreUI(Graphics graphics) {
		graphics.setFont(new Font(FONT_NAME, Font.BOLD, 20));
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
		if (!gameEngine.isGameOver()) {
			switch (key) {
			case Event.LEFT:
				gameEngine.keyLeft();
				break;
			case Event.RIGHT:
				gameEngine.keyRight();
				break;
			case Event.UP:
				gameEngine.keyUp();
				break;
			case Event.DOWN:
				gameEngine.keyDown();
				break;
			default:
			}

		}
		return true;
	}
}