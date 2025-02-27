package parser;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;

import engine.GameEngine;
import tiles.TileType;
import values.TunableParameters;
import wrappers.ReaderWrapper;

public class LevelCreator {
	private static final Logger LOGGER = Logger.getLogger(LevelCreator.class.getName());

	String fileLocationPrefix;
	String fileNameSuffix = TunableParameters.FILE_NAME_SUFFIX;
	ReaderWrapper readerWrapper;

	public LevelCreator(String fileLocationPrefix, ReaderWrapper readerWrapper) {
		this.fileLocationPrefix = fileLocationPrefix;
		this.readerWrapper = readerWrapper;
	}

	private static int prepareLevel(GameEngine gameEngine, BufferedReader reader, int y) throws IOException {
		String line;
		while ((line = reader.readLine()) != null) {
			int x = 0;
			x = processLevel(gameEngine, line, x, y);
			gameEngine.setLevelHorizontalDimension(x);
			y++;
		}
		return y;
	}

	private static int processLevel(GameEngine gameEngine, String line, int x, int y) {
		for (char ch : line.toCharArray()) {
			gameEngine.addTile(x, y, TileType.getTileTypeByChar(ch));
			x++;
		}
		return x;
	}

	public void createLevel(GameEngine gameEngine, int level) {
		BufferedReader reader;
		try {
			reader = readerWrapper.createBufferedReader(getFilePath(level));
		} catch (FileNotFoundException e) {
			LOGGER.log(Level.SEVERE, e.toString(), e);
			gameEngine.setExit(true);
			return;
		}
		try {
			String line = null;
			int y = 0;
			y = prepareLevel(gameEngine, reader, y);
			gameEngine.setLevelVerticalDimension(y);
		} catch (IOException e) {
			LOGGER.log(Level.SEVERE, e.toString(), e);
			gameEngine.setExit(true);
		} finally {
			closeBufferedReader(reader, gameEngine);
		}
	}

	private void closeBufferedReader(BufferedReader reader, GameEngine gameEngine) {
		try {
			reader.close();
		} catch (IOException e) {
			LOGGER.log(Level.SEVERE, e.toString(), e);
			gameEngine.setExit(true);
		}
	}

	String getFilePath(int level) {
		return fileLocationPrefix + level + fileNameSuffix;
	}
}
