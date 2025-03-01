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

}
