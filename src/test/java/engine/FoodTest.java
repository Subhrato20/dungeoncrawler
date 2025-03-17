package engine;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.awt.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import tiles.TileType;

public class FoodTest {
	private GameEngine gameEngine;

	@BeforeEach
	public void setUp() {
		gameEngine = mock(GameEngine.class);
		when(gameEngine.getTileFromCoordinates(anyInt(), anyInt())).thenReturn(TileType.PASSABLE);
	}

	@Test
	public void is_food_initialized() {
		int maxWidth = 10;
		int maxHeight = 10;
		Food food = new Food(gameEngine, maxWidth, maxHeight);
		Point location = food.getLocation();

		assertNotNull(location);
		assertTrue(location.x >= 0 && location.x < maxWidth);
		assertTrue(location.y >= 0 && location.y < maxHeight);
		assertFalse(food.isCollected());
	}

	@Test
	public void is_food_collected() {
		Food food = new Food(gameEngine, 100, 100);
		food.collect();

		assertTrue(food.isCollected());
	}

	@Test
	public void is_food_generated_randomly() {
		int maxWidth = 20;
		int maxHeight = 20;
		Food food1 = new Food(gameEngine, maxWidth, maxHeight);
		Food food2 = new Food(gameEngine, maxWidth, maxHeight);

		assertNotEquals(food1.getLocation(), food2.getLocation());
	}

	@Test
	public void spawining_on_passable() {
		GameEngine mockGameEngine = mock(GameEngine.class);
		when(mockGameEngine.getTileFromCoordinates(5, 5)).thenReturn(TileType.NOT_PASSABLE);
		when(mockGameEngine.getTileFromCoordinates(7, 7)).thenReturn(TileType.PASSABLE);

		Food food = new Food(mockGameEngine, 20, 20);
		assertNotEquals(new Point(5, 5), food.getLocation());
		assertEquals(new Point(7, 7), food.getLocation());

	}

	@Test
	public void should_not_spawining_on_player_tile() {
		GameEngine mockGameEngine = mock(GameEngine.class);
		when(mockGameEngine.getTileFromCoordinates(5, 5)).thenReturn(TileType.PLAYER);
		when(mockGameEngine.getTileFromCoordinates(7, 7)).thenReturn(TileType.PASSABLE);

		Food food = new Food(mockGameEngine, 20, 20);
		assertNotEquals(new Point(5, 5), food.getLocation());
		assertEquals(new Point(7, 7), food.getLocation());

	}

	@Test
	public void should_not_spawn_on_obstacle() {
		GameEngine mockGameEngine = mock(GameEngine.class);
		when(mockGameEngine.getTileFromCoordinates(5, 5)).thenReturn(TileType.OBSTACLE);
		when(mockGameEngine.getTileFromCoordinates(7, 7)).thenReturn(TileType.PASSABLE);

		Food food = new Food(mockGameEngine, 20, 20);

		assertNotEquals(new Point(5, 5), food.getLocation());
		assertEquals(new Point(7, 7), food.getLocation());
	}
}
