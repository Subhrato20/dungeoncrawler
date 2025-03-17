package engine;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.equalTo;
import static org.junit.jupiter.api.Assertions.*;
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
	public void should_increment_game_level_when_eat_count_reaches_6() {
		gameEngine.setLevelHorizontalDimension(20);
		gameEngine.setLevelVerticalDimension(20);
		gameEngine.addTile(10, 10, TileType.PLAYER);

		Food mockFood = Mockito.mock(Food.class);
		when(mockFood.getLocation()).thenReturn(new Point(10, 10));

		gameEngine.setFood(mockFood);

		for (int eatCount = 0; eatCount < 6; eatCount++) {
			gameEngine.detectCollision();
		}

		int actualLevel = gameEngine.getGameLevel();
		assertEquals(2, actualLevel);
		assertEquals(0, gameEngine.getEatCount());
	}

	@Test
	public void should_not_increment_game_level_before_6_food_items() {
		gameEngine.setLevelHorizontalDimension(20);
		gameEngine.setLevelVerticalDimension(20);
		gameEngine.addTile(10, 10, TileType.PLAYER);

		Food mockFood = Mockito.mock(Food.class);
		when(mockFood.getLocation()).thenReturn(new Point(10, 10));
		gameEngine.setFood(mockFood);

		for (int eatCount = 0; eatCount < 5; eatCount++) {
			gameEngine.detectCollision();
		}

		assertEquals(1, gameEngine.getGameLevel());
		assertEquals(5, gameEngine.getEatCount());
	}

	@Test
	public void should_increment_level_exactly_at_6_food_items() {
		gameEngine.setLevelHorizontalDimension(20);
		gameEngine.setLevelVerticalDimension(20);
		gameEngine.addTile(10, 10, TileType.PLAYER);

		Food mockFood = Mockito.mock(Food.class);
		when(mockFood.getLocation()).thenReturn(new Point(10, 10));
		gameEngine.setFood(mockFood);

		for (int eatCount = 0; eatCount < 6; eatCount++) {
			gameEngine.detectCollision();
		}

		assertEquals(2, gameEngine.getGameLevel());
		assertEquals(0, gameEngine.getEatCount());
	}

	@Test
	public void should_not_place_obstacles_at_game_start_level_1() {
		gameEngine.setLevelHorizontalDimension(20);
		gameEngine.setLevelVerticalDimension(20);
		TileType tileAt5x5 = gameEngine.getTileFromCoordinates(5, 5);
		TileType tileAt15x3 = gameEngine.getTileFromCoordinates(15, 3);
		assertNull(tileAt5x5);
		assertNull(tileAt15x3);
	}

	@Test
	public void should_place_obstacles_when_game_level_reaches_2() {
		gameEngine.setLevelHorizontalDimension(20);
		gameEngine.setLevelVerticalDimension(20);
		gameEngine.addTile(10, 10, TileType.PLAYER);
		Food mockFood = Mockito.mock(Food.class);
		when(mockFood.getLocation()).thenReturn(new Point(10, 10));
		gameEngine.setFood(mockFood);
		for (int eatCount = 0; eatCount < 6; eatCount++) {
			gameEngine.detectCollision();
		}
		assertEquals(2, gameEngine.getGameLevel());
		assertEquals(TileType.OBSTACLE, gameEngine.getTileFromCoordinates(5, 5));
		assertEquals(TileType.OBSTACLE, gameEngine.getTileFromCoordinates(15, 3));
	}

	@Test
	public void should_not_place_obstacles_if_outside_level_dimensions() {
		gameEngine.setLevelHorizontalDimension(4);
		gameEngine.setLevelVerticalDimension(4);
		gameEngine.addTile(0, 0, TileType.PLAYER);

		Food mockFood = Mockito.mock(Food.class);
		when(mockFood.getLocation()).thenReturn(new Point(0, 0));
		gameEngine.setFood(mockFood);

		for (int eatCount = 0; eatCount < 6; eatCount++) {
			gameEngine.detectCollision();
		}

		assertEquals(2, gameEngine.getGameLevel());
		assertNull(gameEngine.getTileFromCoordinates(5, 5));
		assertNull(gameEngine.getTileFromCoordinates(15, 3));
	}

	@Test
	public void should_diplay_game_over_when_player_collides_with_obstacle() {
		gameEngine.setLevelHorizontalDimension(20);
		gameEngine.setLevelVerticalDimension(20);
		gameEngine.addTile(4, 5, TileType.PLAYER);

		Food mockFood = Mockito.mock(Food.class);
		when(mockFood.getLocation()).thenReturn(new Point(4, 5));

		gameEngine.setFood(mockFood);
		for (int eatCount = 0; eatCount < 6; eatCount++) {
			gameEngine.detectCollision();
		}

		assertEquals(2, gameEngine.getGameLevel());

		gameEngine.keyRight();

		GameFrame gameFrame = Mockito.mock(GameFrame.class);
		Component mockComponent = Mockito.mock(Component.class);
		when(gameFrame.getComponents()).thenReturn(new Component[] { mockComponent });

		gameEngine.run(gameFrame);

		assertTrue(gameEngine.isGameOver());
	}

	@Test
	public void should_set_victory_when_game_level_exceeds_4() {
		gameEngine.setLevelHorizontalDimension(20);
		gameEngine.setLevelVerticalDimension(20);
		gameEngine.addTile(10, 10, TileType.PLAYER);

		Food mockFood = Mockito.mock(Food.class);
		when(mockFood.getLocation()).thenReturn(new Point(10, 10));
		gameEngine.setFood(mockFood);

		gameEngine.getGameLevel();

		for (int eatCount = 0; eatCount < 24; eatCount++) {
			gameEngine.detectCollision();
		}

		assertTrue(gameEngine.isVictory());
		assertEquals(5, gameEngine.getGameLevel());
	}

	@Test
	public void keyLeft_should_set_growth_direction_to_horizontal() {
		gameEngine.keyLeft();
		assertEquals(GameEngine.GrowthDirection.HORIZONTAL, gameEngine.getGrowthDirection());
	}

	@Test
	public void keyRight_should_set_growth_direction_to_horizontal() {
		gameEngine.keyRight();
		assertEquals(GameEngine.GrowthDirection.HORIZONTAL, gameEngine.getGrowthDirection());
	}

	@Test
	public void keyUp_should_set_growth_direction_to_vertical() {
		gameEngine.keyUp();
		assertEquals(GameEngine.GrowthDirection.VERTICAL, gameEngine.getGrowthDirection());
	}

	@Test
	public void keyDown_should_set_growth_direction_to_vertical() {
		gameEngine.keyDown();
		assertEquals(GameEngine.GrowthDirection.VERTICAL, gameEngine.getGrowthDirection());
	}

	@Test
	public void should_not_detect_collision_when_food_is_outside_horizontal_player_area() {
		gameEngine.setLevelHorizontalDimension(20);
		gameEngine.setLevelVerticalDimension(20);
		gameEngine.addTile(10, 10, TileType.PLAYER);
		Food mockFood = Mockito.mock(Food.class);
		when(mockFood.getLocation()).thenReturn(new Point(12, 10));
		gameEngine.setFood(mockFood);

		gameEngine.detectCollision();

		verify(mockFood, Mockito.never()).collect();
		assertEquals(0, gameEngine.getEatCount());
	}

	@Test
	public void should_not_detect_collision_when_food_is_outside_vertical_player_area() {

		gameEngine.setLevelHorizontalDimension(20);
		gameEngine.setLevelVerticalDimension(20);
		gameEngine.addTile(10, 10, TileType.PLAYER);
		gameEngine.keyUp();

		Food mockFood = Mockito.mock(Food.class);
		when(mockFood.getLocation()).thenReturn(new Point(10, 12));
		gameEngine.setFood(mockFood);

		gameEngine.detectCollision();

		verify(mockFood, Mockito.never()).collect();
		assertEquals(0, gameEngine.getEatCount());
	}

	@Test
	public void should_detect_collision_with_longer_horizontal_player() {
		gameEngine.setLevelHorizontalDimension(20);
		gameEngine.setLevelVerticalDimension(20);
		gameEngine.addTile(10, 10, TileType.PLAYER);

		Food initialFood = Mockito.mock(Food.class);
		when(initialFood.getLocation()).thenReturn(new Point(10, 10));
		gameEngine.setFood(initialFood);
		gameEngine.detectCollision();

		Food edgeFood = Mockito.mock(Food.class);
		when(edgeFood.getLocation()).thenReturn(new Point(9, 10));
		gameEngine.setFood(edgeFood);

		gameEngine.detectCollision();

		verify(edgeFood, Mockito.times(1)).collect();
		assertEquals(2, gameEngine.getEatCount());
	}

	@Test
	public void should_detect_collision_with_longer_vertical_player() {
		gameEngine.setLevelHorizontalDimension(20);
		gameEngine.setLevelVerticalDimension(20);
		gameEngine.addTile(10, 10, TileType.PLAYER);
		gameEngine.keyUp();
		Food initialFood = Mockito.mock(Food.class);
		when(initialFood.getLocation()).thenReturn(new Point(10, 10));
		gameEngine.setFood(initialFood);
		gameEngine.detectCollision();
		Food edgeFood = Mockito.mock(Food.class);
		when(edgeFood.getLocation()).thenReturn(new Point(10, 9));
		gameEngine.setFood(edgeFood);

		gameEngine.detectCollision();

		verify(edgeFood, Mockito.times(1)).collect();
		assertEquals(2, gameEngine.getEatCount());
	}

	@Test
	public void should_not_move_player_when_game_over() {
		gameEngine.setGameOver(true);
		gameEngine.addTile(10, 10, TileType.PLAYER);
		gameEngine.keyRight();

		GameFrame gameFrame = Mockito.mock(GameFrame.class);
		Component mockComponent = Mockito.mock(Component.class);
		when(gameFrame.getComponents()).thenReturn(new Component[] { mockComponent });
		gameEngine.run(gameFrame);

		assertEquals(10, gameEngine.getPlayerXCoordinate());
		assertEquals(10, gameEngine.getPlayerYCoordinate());
	}

	@Test
	public void should_not_place_obstacle_at_player_position() {
		gameEngine.setLevelHorizontalDimension(20);
		gameEngine.setLevelVerticalDimension(20);
		gameEngine.addTile(5, 5, TileType.PLAYER);

		Food mockFood = Mockito.mock(Food.class);
		when(mockFood.getLocation()).thenReturn(new Point(10, 10));
		gameEngine.setFood(mockFood);

		for (int eatCount = 0; eatCount < 30; eatCount++) {
			gameEngine.detectCollision();
		}

		assertNotEquals(TileType.OBSTACLE, gameEngine.getTileFromCoordinates(5, 5));
	}

	@Test
	public void should_handle_null_player_coordinates() {
		gameEngine = new GameEngine(levelCreator);

		assertEquals(0, gameEngine.getPlayerXCoordinate());
		assertEquals(0, gameEngine.getPlayerYCoordinate());
	}

	@Test
	public void movePlayerContinuously_should_respect_cool_down_period() {
		gameEngine.setLevelHorizontalDimension(20);
		gameEngine.setLevelVerticalDimension(20);
		gameEngine.addTile(10, 10, TileType.PLAYER);
		gameEngine.keyRight();

		GameFrame gameFrame = Mockito.mock(GameFrame.class);
		Component mockComponent = Mockito.mock(Component.class);
		when(gameFrame.getComponents()).thenReturn(new Component[] { mockComponent });

		gameEngine.run(gameFrame);
		int firstPosition = gameEngine.getPlayerXCoordinate();
		gameEngine.run(gameFrame);
		int secondPosition = gameEngine.getPlayerXCoordinate();

		assertEquals(firstPosition, secondPosition);
	}

	@Test
	public void should_increment_player_length_when_eating_food() {
		gameEngine.setLevelHorizontalDimension(20);
		gameEngine.setLevelVerticalDimension(20);
		gameEngine.addTile(10, 10, TileType.PLAYER);

		int initialLength = gameEngine.getPlayerLength();

		Food mockFood = Mockito.mock(Food.class);
		when(mockFood.getLocation()).thenReturn(new Point(10, 10));
		gameEngine.setFood(mockFood);

		gameEngine.detectCollision();

		assertEquals(initialLength + 1, gameEngine.getPlayerLength());
	}

	@Test
	public void should_not_move_when_direction_is_none() {
		gameEngine.setLevelHorizontalDimension(20);
		gameEngine.setLevelVerticalDimension(20);
		gameEngine.addTile(10, 10, TileType.PLAYER);

		GameFrame gameFrame = Mockito.mock(GameFrame.class);
		Component mockComponent = Mockito.mock(Component.class);
		when(gameFrame.getComponents()).thenReturn(new Component[] { mockComponent });
		gameEngine.run(gameFrame);

		assertEquals(10, gameEngine.getPlayerXCoordinate());
		assertEquals(10, gameEngine.getPlayerYCoordinate());
	}

	@Test
	public void should_not_run_when_exit_is_true() {
		gameEngine.setExit(true);

		GameFrame gameFrame = Mockito.mock(GameFrame.class);
		Component mockComponent = Mockito.mock(Component.class);
		when(gameFrame.getComponents()).thenReturn(new Component[] { mockComponent });

		gameEngine.run(gameFrame);

		verify(mockComponent, Mockito.never()).repaint();
	}

	@Test
	public void should_reduce_move_delay_to_250_when_game_level_reaches_4() {
		gameEngine.setLevelHorizontalDimension(20);
		gameEngine.setLevelVerticalDimension(20);
		gameEngine.addTile(10, 10, TileType.PLAYER);

		Food mockFood = Mockito.mock(Food.class);
		when(mockFood.getLocation()).thenReturn(new Point(10, 10));
		gameEngine.setFood(mockFood);

		for (int i = 0; i < 6 * 3; i++) {
			gameEngine.detectCollision();
		}
		assertEquals(4, gameEngine.getGameLevel());

		assertEquals(250, gameEngine.getMinTimeBetweenMovesMs());
	}

	@Test
	public void should_start_with_initial_delay_of_500_ms() {
		int initialDelay = gameEngine.getMinTimeBetweenMovesMs();
		assertEquals(500, initialDelay);
	}

}
