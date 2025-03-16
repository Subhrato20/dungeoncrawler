package engine;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.equalTo;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.awt.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.MockitoAnnotations;

import parser.LevelCreator;
import tiles.TileType;
import ui.GameFrame;

public class GameEngineTest {

	private static final int ZERO = 0;
	private static final int ONE = 1;

	@InjectMocks
	private GameEngine gameEngine;

	@Mock
	private LevelCreator levelCreator;

	@BeforeEach
	public void setUp() throws Exception {
		MockitoAnnotations.openMocks(this);
		int level = 1;
		Mockito.verify(levelCreator, Mockito.times(level)).createLevel(gameEngine, level);
	}

	@Test
	public void run() {
		GameFrame gameFrame = Mockito.mock(GameFrame.class);
		Component component = Mockito.mock(Component.class);
		when(gameFrame.getComponents()).thenReturn(new Component[] { component });
		gameEngine.run(gameFrame);
		Mockito.verify(component, Mockito.times(1)).repaint();
	}

	@Test
	public void add_and_get_tile() {
		TileType tileType = TileType.PASSABLE;
		gameEngine.addTile(ZERO, ONE, TileType.PASSABLE);
		TileType actual = gameEngine.getTileFromCoordinates(ZERO, ONE);
		assertThat(actual, equalTo(tileType));
	}

	@Test
	public void set_and_get_horizontal_dimension() {
		gameEngine.setLevelHorizontalDimension(ONE);
		int actual = gameEngine.getLevelHorizontalDimension();
		assertThat(actual, equalTo(ONE));
	}

	@Test
	public void set_and_get_vertical_dimension() {
		gameEngine.setLevelVerticalDimension(ONE);
		int actual = gameEngine.getLevelVerticalDimension();
		assertThat(actual, equalTo(ONE));
	}

	@Test
	public void add_and_get_player_coordinates() {
		TileType tileType = TileType.PLAYER;
		gameEngine.addTile(ZERO, ONE, tileType);
		int actualX = gameEngine.getPlayerXCoordinate();
		int actualY = gameEngine.getPlayerYCoordinate();
		assertThat(actualX, equalTo(ZERO));
		assertThat(actualY, equalTo(ONE));
	}

	@Test
	public void set_and_get_exit() {
		boolean exit = true;
		gameEngine.setExit(exit);
		boolean actual = gameEngine.isExit();
		assertThat(actual, equalTo(exit));
	}

	@Test
	public void detect_food_and_player_collision() {
		gameEngine.setLevelHorizontalDimension(20);
		gameEngine.setLevelVerticalDimension(20);
		gameEngine.addTile(10, 10, TileType.PLAYER);
		Food mockFood = Mockito.mock(Food.class);
		when(mockFood.getLocation()).thenReturn(new Point(10, 10));

		gameEngine.setFood(mockFood);

		gameEngine.detectCollision();

		verify(mockFood, Mockito.times(ONE)).collect();

	}

	@Test
	public void increment_the_eat_count() {
		gameEngine.setLevelHorizontalDimension(20);
		gameEngine.setLevelVerticalDimension(20);
		gameEngine.addTile(10, 10, TileType.PLAYER);

		Food mockFood = Mockito.mock(Food.class);
		when(mockFood.getLocation()).thenReturn(new Point(10, 10));

		gameEngine.setFood(mockFood);

		gameEngine.detectCollision();

		int eatCount = gameEngine.getEatCount();

		assertEquals(1, eatCount);

	}

	@Test
	public void food_respawn_at_new_location() {
		gameEngine.addTile(10, 10, TileType.PLAYER);
		Food mockFood = Mockito.mock(Food.class);
		when(mockFood.getLocation()).thenReturn(new Point(20, 20));
		gameEngine.setFood(mockFood);
		gameEngine.detectCollision();

		Point newLocation = gameEngine.getFood().getLocation();
		assertNotEquals(new Point(10, 10), newLocation);
	}

	@Test
	public void should_not_throw_exception_when_food_is_null() {
		gameEngine.setLevelHorizontalDimension(20);
		gameEngine.setLevelVerticalDimension(20);
		gameEngine.addTile(10, 10, TileType.PLAYER);

		gameEngine.setFood(null);
		gameEngine.detectCollision();

		assertEquals(0, gameEngine.getEatCount());
	}

	@Test
	public void should_increment_game_level_when_eat_count_reaches_30() {
		gameEngine.setLevelHorizontalDimension(20);
		gameEngine.setLevelVerticalDimension(20);
		gameEngine.addTile(10, 10, TileType.PLAYER);

		Food mockFood = Mockito.mock(Food.class);
		when(mockFood.getLocation()).thenReturn(new Point(10, 10));

		gameEngine.setFood(mockFood);

		for (int i = 0; i < 30; i++) {
			gameEngine.detectCollision();
		}

		int actualLevel = gameEngine.getGameLevel();
		assertEquals(2, actualLevel);
		assertEquals(0, gameEngine.getEatCount());
	}

	@Test
	public void should_not_increment_game_level_before_30_food_items() {
		gameEngine.setLevelHorizontalDimension(20);
		gameEngine.setLevelVerticalDimension(20);
		gameEngine.addTile(10, 10, TileType.PLAYER);

		Food mockFood = Mockito.mock(Food.class);
		when(mockFood.getLocation()).thenReturn(new Point(10, 10));
		gameEngine.setFood(mockFood);

		for (int i = 0; i < 29; i++) {
			gameEngine.detectCollision();
		}

		assertEquals(1, gameEngine.getGameLevel());
		assertEquals(29, gameEngine.getEatCount());
	}

	@Test
	public void should_increment_level_exactly_at_30_food_items() {
		gameEngine.setLevelHorizontalDimension(20);
		gameEngine.setLevelVerticalDimension(20);
		gameEngine.addTile(10, 10, TileType.PLAYER);

		Food mockFood = Mockito.mock(Food.class);
		when(mockFood.getLocation()).thenReturn(new Point(10, 10));
		gameEngine.setFood(mockFood);

		for (int i = 0; i < 30; i++) {
			gameEngine.detectCollision();
		}

		assertEquals(2, gameEngine.getGameLevel());
		assertEquals(0, gameEngine.getEatCount());
	}

}
