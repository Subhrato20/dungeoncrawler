package ui;

import static org.junit.jupiter.api.Assertions.assertSame;

import java.awt.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.MockitoAnnotations;

import engine.Food;
import engine.GameEngine;
import tiles.TileType;

public class GamePanelTest {

	int width = 50;
	int horizontalDimension = 5;
	int height = 60;
	int verticalDimension = 6;
	int tileWidth = width / horizontalDimension;
	int tileHeight = height / verticalDimension;

	@InjectMocks
	GamePanel gamePanel;
	@Mock
	GameEngine gameEngine;
	@Mock
	TilePainter tilePainter;

	@BeforeEach
	public void setUp() throws Exception {
		MockitoAnnotations.openMocks(this);
		Mockito.when(gameEngine.getLevelHorizontalDimension()).thenReturn(horizontalDimension);
		Mockito.when(gameEngine.getLevelVerticalDimension()).thenReturn(verticalDimension);
		gamePanel = new GamePanel(gameEngine, tilePainter);
		gamePanel.setSize(width, height);
		gamePanel.init();
	}

	@Test
	public void paint() {
		Graphics graphics = Mockito.mock(Graphics.class);
		int playerXCoordinate = 2;
		int playerYCoordinate = 3;
		int playerLength = 1;

		Mockito.when(gameEngine.getPlayerXCoordinate()).thenReturn(playerXCoordinate);
		Mockito.when(gameEngine.getPlayerYCoordinate()).thenReturn(playerYCoordinate);
		Mockito.when(gameEngine.getEatCount()).thenReturn(0);
		Mockito.when(gameEngine.getPlayerLength()).thenReturn(playerLength);
		Mockito.when(gameEngine.getFood()).thenReturn(Mockito.mock(Food.class));

		gamePanel.paint(graphics);

		Mockito.verify(tilePainter, Mockito.atLeastOnce()).paintTiles(graphics, gameEngine, tileWidth, tileHeight);
		Mockito.verify(tilePainter, Mockito.atLeastOnce()).paintPlayer(graphics, playerXCoordinate, playerYCoordinate,
				tileWidth, tileHeight, TileType.PLAYER, playerLength);
		Mockito.verify(tilePainter, Mockito.atLeastOnce()).paintFood(graphics, gameEngine.getFood(), tileWidth,
				tileHeight, TileType.FOOD);
	}

	@Test
	public void update() {
		Graphics dbg = Mockito.mock(Graphics.class);
		Image dbImage = Mockito.mock(Image.class);
		Mockito.when(dbImage.getGraphics()).thenReturn(dbg);

		gamePanel = Mockito.mock(GamePanel.class, Mockito.CALLS_REAL_METHODS);
		Mockito.when(gamePanel.getWidth()).thenReturn(width);
		Mockito.when(gamePanel.getHeight()).thenReturn(height);
		Mockito.when(gamePanel.createImage(width, height)).thenReturn(dbImage);
		Mockito.doNothing().when(gamePanel).paint(dbg);
		Graphics graphics = Mockito.mock(Graphics.class);
		gamePanel.update(graphics);
		gamePanel.update(graphics);
		Mockito.verify(gamePanel, Mockito.times(1)).createImage(width, height);
		Mockito.verify(gamePanel, Mockito.times(3)).getWidth();
		Mockito.verify(gamePanel, Mockito.times(3)).getHeight();
		Mockito.verify(gamePanel, Mockito.times(2)).paint(dbg);
		Mockito.verify(dbImage, Mockito.times(2)).getGraphics();

		Mockito.verify(graphics, Mockito.times(2)).drawImage(dbImage, 0, 0, gamePanel);
	}

	@Test
	public void key_left() {
		gamePanel.keyDown(null, Event.LEFT);
		Mockito.verify(gameEngine, Mockito.times(1)).keyLeft();
	}

	@Test
	public void key_right() {
		gamePanel.keyDown(null, Event.RIGHT);
		Mockito.verify(gameEngine, Mockito.times(1)).keyRight();
	}

	@Test
	public void key_up() {
		gamePanel.keyDown(null, Event.UP);
		Mockito.verify(gameEngine, Mockito.times(1)).keyUp();
	}

	@Test
	public void key_down() {
		gamePanel.keyDown(null, Event.DOWN);
		Mockito.verify(gameEngine, Mockito.times(1)).keyDown();
	}

	@Test
	public void key_escape() {
		boolean actual = gamePanel.keyDown(null, Event.ESCAPE);
		assertSame(true, actual);
	}

	@Test
	public void is_score_updating() {
		Graphics graphics = Mockito.mock(Graphics.class);
		Mockito.when(gameEngine.getEatCount()).thenReturn(5);
		gamePanel.paint(graphics);
		Mockito.verify(graphics).drawString("Score: 5", 20, 30);
	}

	@Test
	public void is_score_zero() {
		Graphics graphics = Mockito.mock(Graphics.class);
		Mockito.when(gameEngine.getEatCount()).thenReturn(0);
		gamePanel.paint(graphics);
		Mockito.verify(graphics).drawString("Score: 0", 20, 30);
	}

	@Test
	public void is_score_large_number() {
		Graphics graphics = Mockito.mock(Graphics.class);
		Mockito.when(gameEngine.getEatCount()).thenReturn(123456789);
		gamePanel.paint(graphics);
		Mockito.verify(graphics).drawString("Score: 123456789", 20, 30);
	}

	@Test
	public void is_font_of_score_Arial_and_BOLD() {
		Graphics graphics = Mockito.mock(Graphics.class);
		Mockito.when(gameEngine.getEatCount()).thenReturn(10);
		Mockito.when(gameEngine.getGameLevel()).thenReturn(1);
		gamePanel.paint(graphics);
		Mockito.verify(graphics, Mockito.atLeastOnce()).setFont(new Font("Arial", Font.BOLD, 20));
	}

	@Test
	public void is_font_of_score_printing_in_White_Color() {
		Graphics graphics = Mockito.mock(Graphics.class);
		Mockito.when(gameEngine.getEatCount()).thenReturn(10);
		Mockito.when(gameEngine.getGameLevel()).thenReturn(1);
		gamePanel.paint(graphics);
		Mockito.verify(graphics, Mockito.atLeastOnce()).setColor(Color.WHITE);
	}

	@Test
	public void is_level_updating() {
		Graphics graphics = Mockito.mock(Graphics.class);
		Mockito.when(gameEngine.getGameLevel()).thenReturn(2);
		Mockito.when(gameEngine.getEatCount()).thenReturn(0);
		gamePanel.paint(graphics);
		Mockito.verify(graphics).drawString("Level: 2", 20, 50);
	}

	@Test
	public void is_level_one() {
		Graphics graphics = Mockito.mock(Graphics.class);
		Mockito.when(gameEngine.getGameLevel()).thenReturn(1);
		Mockito.when(gameEngine.getEatCount()).thenReturn(0);
		gamePanel.paint(graphics);
		Mockito.verify(graphics).drawString("Level: 1", 20, 50);
	}

	@Test
	public void is_level_large_number() {
		Graphics graphics = Mockito.mock(Graphics.class);
		Mockito.when(gameEngine.getGameLevel()).thenReturn(99999);
		Mockito.when(gameEngine.getEatCount()).thenReturn(0);
		gamePanel.paint(graphics);
		Mockito.verify(graphics).drawString("Level: 99999", 20, 50);
	}

	@Test
	public void is_font_of_level_Arial_and_BOLD() {
		Graphics graphics = Mockito.mock(Graphics.class);
		Mockito.when(gameEngine.getGameLevel()).thenReturn(5);
		Mockito.when(gameEngine.getEatCount()).thenReturn(0);
		gamePanel.paint(graphics);
		Mockito.verify(graphics, Mockito.atLeastOnce()).setFont(new Font("Arial", Font.BOLD, 20));
	}

	@Test
	public void is_font_of_level_printing_in_White_Color() {
		Graphics graphics = Mockito.mock(Graphics.class);
		Mockito.when(gameEngine.getGameLevel()).thenReturn(5);
		Mockito.when(gameEngine.getEatCount()).thenReturn(0);
		gamePanel.paint(graphics);
		Mockito.verify(graphics, Mockito.atLeastOnce()).setColor(Color.WHITE);
	}

}
