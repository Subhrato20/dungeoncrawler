package ui;

import java.awt.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;

import engine.Food;
import engine.GameEngine;
import engine.GameEngine.GrowthDirection;
import tiles.TileType;
import values.TileColorMap;

public class TilePainterTest {

	private final int TILE_WIDTH = 10;
	private final int TILE_HEIGHT = 20;
	private final int X = 2;
	private final int Y = 3;

	@Mock
	Graphics graphics;
	@Mock
	GameEngine gameEngine;
	@InjectMocks
	TilePainter tilePainter;

	Food food;

	@BeforeEach
	public void setUp() {
		MockitoAnnotations.openMocks(this);
	}

	@Test
	public void paint_tiles() {
		Mockito.when(gameEngine.getLevelHorizontalDimension()).thenReturn(X);
		Mockito.when(gameEngine.getLevelVerticalDimension()).thenReturn(Y);
		Mockito.when(gameEngine.getTileFromCoordinates(1, 1)).thenReturn(TileType.NOT_PASSABLE);
		Mockito.when(gameEngine.getTileFromCoordinates(AdditionalMatchers.not(ArgumentMatchers.eq(1)),
				AdditionalMatchers.not(ArgumentMatchers.eq(1)))).thenReturn(TileType.PASSABLE);

		tilePainter.paintTiles(graphics, gameEngine, TILE_WIDTH, TILE_HEIGHT);

		InOrder inOrder = Mockito.inOrder(graphics);
		inOrder.verify(graphics).setColor(TileColorMap.get(TileType.PASSABLE));
		inOrder.verify(graphics).fillRect(0, 0, 10, 20);
		inOrder.verify(graphics).fillRect(0, 20, 10, 20);
		inOrder.verify(graphics).fillRect(0, 40, 10, 20);
		inOrder.verify(graphics).fillRect(10, 0, 10, 20);
		inOrder.verify(graphics).setColor(TileColorMap.get(TileType.NOT_PASSABLE));
		inOrder.verify(graphics).fillRect(10, 20, 10, 20);
		inOrder.verify(graphics).fillRect(10, 40, 10, 20);
	}

	@Test
	public void paint_player_with_length_1() {
		tilePainter.paintPlayer(graphics, gameEngine, X, Y, TILE_WIDTH, TILE_HEIGHT, TileType.PLAYER, 1);
		Mockito.verify(graphics).fillRect(20, 60, 10, 20);
	}

	@Test
	public void paint_player_with_length_3_horizontal() {
		int playerLength = 3;
		Mockito.when(gameEngine.getGrowthDirection()).thenReturn(GrowthDirection.HORIZONTAL);
		tilePainter.paintPlayer(graphics, gameEngine, X, Y, TILE_WIDTH, TILE_HEIGHT, TileType.PLAYER, playerLength);
		int expectedWidth = TILE_WIDTH * playerLength;
		int xPos = X * TILE_WIDTH - (expectedWidth - TILE_WIDTH) / 2;
		Mockito.verify(graphics).fillRect(xPos, Y * TILE_HEIGHT, expectedWidth, TILE_HEIGHT);
	}

	@Test
	public void paint_player_with_length_3_vertical() {
		int playerLength = 3;
		Mockito.when(gameEngine.getGrowthDirection()).thenReturn(GrowthDirection.VERTICAL);
		tilePainter.paintPlayer(graphics, gameEngine, X, Y, TILE_WIDTH, TILE_HEIGHT, TileType.PLAYER, playerLength);
		int expectedHeight = TILE_HEIGHT * playerLength;
		int yPos = Y * TILE_HEIGHT - (expectedHeight - TILE_HEIGHT) / 2;
		Mockito.verify(graphics).fillRect(X * TILE_WIDTH, yPos, TILE_WIDTH, expectedHeight);
	}

	@Test
	public void paint_player_with_large_length_horizontal() {
		int playerLength = 1450;
		Mockito.when(gameEngine.getGrowthDirection()).thenReturn(GrowthDirection.HORIZONTAL);
		tilePainter.paintPlayer(graphics, gameEngine, X, Y, TILE_WIDTH, TILE_HEIGHT, TileType.PLAYER, playerLength);
		int expectedWidth = TILE_WIDTH * playerLength;
		int xPos = X * TILE_WIDTH - (expectedWidth - TILE_WIDTH) / 2;
		Mockito.verify(graphics).fillRect(xPos, Y * TILE_HEIGHT, expectedWidth, TILE_HEIGHT);
	}

	@Test
	public void paint_player_with_large_length_vertical() {
		int playerLength = 1450;
		Mockito.when(gameEngine.getGrowthDirection()).thenReturn(GrowthDirection.VERTICAL);
		tilePainter.paintPlayer(graphics, gameEngine, X, Y, TILE_WIDTH, TILE_HEIGHT, TileType.PLAYER, playerLength);
		int expectedHeight = TILE_HEIGHT * playerLength;
		int yPos = Y * TILE_HEIGHT - (expectedHeight - TILE_HEIGHT) / 2;
		Mockito.verify(graphics).fillRect(X * TILE_WIDTH, yPos, TILE_WIDTH, expectedHeight);
	}

	@Test
	public void paint_food_when_not_collected() {
		Food food = Mockito.mock(Food.class);
		Mockito.when(food.getLocation()).thenReturn(new Point(X, Y));
		Mockito.when(food.isCollected()).thenReturn(false);

		tilePainter.paintFood(graphics, food, TILE_WIDTH, TILE_HEIGHT, TileType.FOOD);

		InOrder inOrder = Mockito.inOrder(graphics);
		inOrder.verify(graphics).setColor(Color.RED);
		inOrder.verify(graphics).fillOval(20, 60, 10, 20);
	}

	@Test
	public void do_not_paint_food_when_collected() {
		Food food = Mockito.mock(Food.class);
		Mockito.when(food.isCollected()).thenReturn(true);

		tilePainter.paintFood(graphics, food, TILE_WIDTH, TILE_HEIGHT, TileType.FOOD);

		Mockito.verifyNoInteractions(graphics);
	}
}