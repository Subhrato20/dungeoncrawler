package engine;

import static org.mockito.Mockito.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import tiles.TileType;

public class PlayerMovementTest {

	private GameEngine gameEngine;
	private PlayerMovement playerMovement;

	@BeforeEach
	void setUp() {
		gameEngine = mock(GameEngine.class);
		playerMovement = new PlayerMovement(gameEngine);
	}

	@Test
	void should_move_left_with_in_bounds_level1() {
		when(gameEngine.getPlayerXCoordinate()).thenReturn(5);
		when(gameEngine.getPlayerYCoordinate()).thenReturn(5);
		when(gameEngine.getLevelHorizontalDimension()).thenReturn(10);
		when(gameEngine.getGameLevel()).thenReturn(1);
		playerMovement.moveLeft();
		verify(gameEngine).setPlayer(4, 5);
	}

	@Test
	void should_go_to_right_level1_from_0() {
		when(gameEngine.getPlayerXCoordinate()).thenReturn(0);
		when(gameEngine.getPlayerYCoordinate()).thenReturn(5);
		when(gameEngine.getLevelHorizontalDimension()).thenReturn(10);
		when(gameEngine.getGameLevel()).thenReturn(1);
		playerMovement.moveLeft();
		verify(gameEngine).setPlayer(9, 5);
	}

	@Test
	void should_not_move_left_beyond_boundary_level_3() {
		when(gameEngine.getPlayerXCoordinate()).thenReturn(0);
		when(gameEngine.getPlayerYCoordinate()).thenReturn(5);
		when(gameEngine.getGameLevel()).thenReturn(3);
		playerMovement.moveLeft();
		verify(gameEngine, never()).setPlayer(anyInt(), anyInt());
	}

	@Test
	void should_not_move_to_left_wall_from_level3() {
		when(gameEngine.getPlayerXCoordinate()).thenReturn(5);
		when(gameEngine.getPlayerYCoordinate()).thenReturn(5);
		when(gameEngine.getGameLevel()).thenReturn(3);
		when(gameEngine.getTileFromCoordinates(4, 5)).thenReturn(TileType.NOT_PASSABLE);
		playerMovement.moveLeft();
		verify(gameEngine, never()).setPlayer(anyInt(), anyInt());
	}

	@Test
	void should_move_left_into_passable_tile_level3() {
		when(gameEngine.getPlayerXCoordinate()).thenReturn(5);
		when(gameEngine.getPlayerYCoordinate()).thenReturn(5);
		when(gameEngine.getLevelHorizontalDimension()).thenReturn(10);
		when(gameEngine.getGameLevel()).thenReturn(3);
		when(gameEngine.getTileFromCoordinates(4, 5)).thenReturn(TileType.PASSABLE);
		playerMovement.moveLeft();
		verify(gameEngine).setPlayer(4, 5);
	}

	@Test
	void should_move_right_within_bounds_level1() {
		when(gameEngine.getPlayerXCoordinate()).thenReturn(5);
		when(gameEngine.getPlayerYCoordinate()).thenReturn(5);
		when(gameEngine.getLevelHorizontalDimension()).thenReturn(10);
		when(gameEngine.getGameLevel()).thenReturn(1);
		playerMovement.moveRight();
		verify(gameEngine).setPlayer(6, 5);
	}

	@Test
	void should_wrap_around_left_level2_from_maxX() {
		when(gameEngine.getPlayerXCoordinate()).thenReturn(9);
		when(gameEngine.getPlayerYCoordinate()).thenReturn(5);
		when(gameEngine.getLevelHorizontalDimension()).thenReturn(10);
		when(gameEngine.getGameLevel()).thenReturn(2);
		playerMovement.moveRight();
		verify(gameEngine).setPlayer(0, 5);
	}

	@Test
	void should_not_move_right_beyond_boundary_level3() {
		when(gameEngine.getPlayerXCoordinate()).thenReturn(9);
		when(gameEngine.getPlayerYCoordinate()).thenReturn(5);
		when(gameEngine.getLevelHorizontalDimension()).thenReturn(10);
		when(gameEngine.getGameLevel()).thenReturn(3);
		playerMovement.moveRight();
		verify(gameEngine, never()).setPlayer(anyInt(), anyInt());
	}

	@Test
	void should_not_move_right_into_wall_from_level3() {
		when(gameEngine.getPlayerXCoordinate()).thenReturn(5);
		when(gameEngine.getPlayerYCoordinate()).thenReturn(5);
		when(gameEngine.getGameLevel()).thenReturn(3);
		when(gameEngine.getTileFromCoordinates(6, 5)).thenReturn(TileType.NOT_PASSABLE);
		playerMovement.moveRight();
		verify(gameEngine, never()).setPlayer(anyInt(), anyInt());
	}

	@Test
	void should_move_up_within_bounds_level1() {
		when(gameEngine.getPlayerXCoordinate()).thenReturn(5);
		when(gameEngine.getPlayerYCoordinate()).thenReturn(5);
		when(gameEngine.getLevelVerticalDimension()).thenReturn(10);
		when(gameEngine.getGameLevel()).thenReturn(1);
		playerMovement.moveUp();
		verify(gameEngine).setPlayer(5, 4);
	}

	@Test
	void should_wrap_around_to_bottom_level2_from_0() {
		when(gameEngine.getPlayerXCoordinate()).thenReturn(5);
		when(gameEngine.getPlayerYCoordinate()).thenReturn(0);
		when(gameEngine.getLevelVerticalDimension()).thenReturn(10);
		when(gameEngine.getGameLevel()).thenReturn(2);
		playerMovement.moveUp();
		verify(gameEngine).setPlayer(5, 9);
	}

	@Test
	void should_not_move_up_beyond_boundary_level3() {
		when(gameEngine.getPlayerXCoordinate()).thenReturn(5);
		when(gameEngine.getPlayerYCoordinate()).thenReturn(0);
		when(gameEngine.getGameLevel()).thenReturn(3);
		playerMovement.moveUp();
		verify(gameEngine, never()).setPlayer(anyInt(), anyInt());
	}

	@Test
	void should_not_move_up_into_wall_level3() {
		when(gameEngine.getPlayerXCoordinate()).thenReturn(5);
		when(gameEngine.getPlayerYCoordinate()).thenReturn(5);
		when(gameEngine.getGameLevel()).thenReturn(3);
		when(gameEngine.getTileFromCoordinates(5, 4)).thenReturn(TileType.NOT_PASSABLE);
		playerMovement.moveUp();
		verify(gameEngine, never()).setPlayer(anyInt(), anyInt());
	}

	@Test
	void should_move_up_into_passable_tile_level3() {
		when(gameEngine.getPlayerXCoordinate()).thenReturn(5);
		when(gameEngine.getPlayerYCoordinate()).thenReturn(5);
		when(gameEngine.getLevelVerticalDimension()).thenReturn(10);
		when(gameEngine.getGameLevel()).thenReturn(3);
		when(gameEngine.getTileFromCoordinates(5, 4)).thenReturn(TileType.PASSABLE);
		playerMovement.moveUp();
		verify(gameEngine).setPlayer(5, 4);
	}

	@Test
	void should_move_down_within_bounds_level1() {
		when(gameEngine.getPlayerXCoordinate()).thenReturn(5);
		when(gameEngine.getPlayerYCoordinate()).thenReturn(5);
		when(gameEngine.getLevelVerticalDimension()).thenReturn(10);
		when(gameEngine.getGameLevel()).thenReturn(1);
		playerMovement.moveDown();
		verify(gameEngine).setPlayer(5, 6);
	}

	@Test
	void should_wrap_around_top_level2_from_maxY() {
		when(gameEngine.getPlayerXCoordinate()).thenReturn(5);
		when(gameEngine.getPlayerYCoordinate()).thenReturn(9);
		when(gameEngine.getLevelVerticalDimension()).thenReturn(10);
		when(gameEngine.getGameLevel()).thenReturn(2);
		playerMovement.moveDown();
		verify(gameEngine).setPlayer(5, 0);
	}

	@Test
	void should_not_move_down_beyond_boundary_level3() {
		when(gameEngine.getPlayerXCoordinate()).thenReturn(5);
		when(gameEngine.getPlayerYCoordinate()).thenReturn(9);
		when(gameEngine.getLevelVerticalDimension()).thenReturn(10);
		when(gameEngine.getGameLevel()).thenReturn(3);
		playerMovement.moveDown();
		verify(gameEngine, never()).setPlayer(anyInt(), anyInt());
	}

	@Test
	void should_not_move_down_into_wall_level3() {
		when(gameEngine.getPlayerXCoordinate()).thenReturn(5);
		when(gameEngine.getPlayerYCoordinate()).thenReturn(5);
		when(gameEngine.getGameLevel()).thenReturn(3);
		when(gameEngine.getTileFromCoordinates(5, 6)).thenReturn(TileType.NOT_PASSABLE);
		playerMovement.moveDown();
		verify(gameEngine, never()).setPlayer(anyInt(), anyInt());
	}

	@Test
	void should_move_left_to_zero_in_level1() {
		when(gameEngine.getPlayerXCoordinate()).thenReturn(1);
		when(gameEngine.getPlayerYCoordinate()).thenReturn(5);
		when(gameEngine.getLevelHorizontalDimension()).thenReturn(10);
		when(gameEngine.getGameLevel()).thenReturn(1);
		playerMovement.moveLeft();
		verify(gameEngine).setPlayer(0, 5);
	}

	@Test
	void should_wrap_right_in_level1_from_maxX() {
		when(gameEngine.getPlayerXCoordinate()).thenReturn(9);
		when(gameEngine.getPlayerYCoordinate()).thenReturn(5);
		when(gameEngine.getLevelHorizontalDimension()).thenReturn(10);
		when(gameEngine.getGameLevel()).thenReturn(1);
		playerMovement.moveRight();
		verify(gameEngine).setPlayer(0, 5);
	}

	@Test
	void should_move_up_to_zero_in_level1() {
		when(gameEngine.getPlayerXCoordinate()).thenReturn(5);
		when(gameEngine.getPlayerYCoordinate()).thenReturn(1);
		when(gameEngine.getLevelVerticalDimension()).thenReturn(10);
		when(gameEngine.getGameLevel()).thenReturn(1);
		playerMovement.moveUp();
		verify(gameEngine).setPlayer(5, 0);
	}

	@Test
	void should_wrap_down_in_level1_from_maxY() {
		when(gameEngine.getPlayerXCoordinate()).thenReturn(5);
		when(gameEngine.getPlayerYCoordinate()).thenReturn(9);
		when(gameEngine.getLevelVerticalDimension()).thenReturn(10);
		when(gameEngine.getGameLevel()).thenReturn(1);
		playerMovement.moveDown();
		verify(gameEngine).setPlayer(5, 0);
	}

	@Test
	void should_move_left_into_blocked_tile_in_level2() {
		when(gameEngine.getPlayerXCoordinate()).thenReturn(5);
		when(gameEngine.getPlayerYCoordinate()).thenReturn(5);
		when(gameEngine.getLevelHorizontalDimension()).thenReturn(10);
		when(gameEngine.getGameLevel()).thenReturn(2);
		when(gameEngine.getTileFromCoordinates(4, 5)).thenReturn(TileType.NOT_PASSABLE);
		playerMovement.moveLeft();
		verify(gameEngine).setPlayer(4, 5);
	}

	@Test
	void should_not_wrap_right_in_level3() {
		when(gameEngine.getPlayerXCoordinate()).thenReturn(9);
		when(gameEngine.getPlayerYCoordinate()).thenReturn(5);
		when(gameEngine.getLevelHorizontalDimension()).thenReturn(10);
		when(gameEngine.getGameLevel()).thenReturn(3);
		playerMovement.moveRight();
		verify(gameEngine, never()).setPlayer(anyInt(), anyInt());
	}

	@Test
	void should_move_down_into_passable_tile_level3() {
		when(gameEngine.getPlayerXCoordinate()).thenReturn(5);
		when(gameEngine.getPlayerYCoordinate()).thenReturn(5);
		when(gameEngine.getLevelVerticalDimension()).thenReturn(10);
		when(gameEngine.getGameLevel()).thenReturn(3);
		when(gameEngine.getTileFromCoordinates(5, 6)).thenReturn(TileType.PASSABLE);
		playerMovement.moveDown();
		verify(gameEngine).setPlayer(5, 6);
	}

}
