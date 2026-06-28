package com.chase.battleship.core;

import java.util.Random;

public final class BoardUtils {
	private static final ShipType[] DEFAULT_FLEET = {
		ShipType.CARRIER,
		ShipType.BATTLESHIP,
		ShipType.CRUISER,
		ShipType.SUBMARINE,
		ShipType.DESTROYER
	};

	private static final Random RANDOM = new Random();

	private BoardUtils() {}

	public static void randomFleetPlacement(Board board) {
		board.reset();
		for(ShipType type : DEFAULT_FLEET) {
			placeRandomShip(board, type);
		}
	}

	private static void placeRandomShip(Board board, ShipType type) {
		while(true) {
			boolean horizontal = RANDOM.nextBoolean();
			int maxRow = horizontal ? board.getRows() : board.getRows() - type.getLength() + 1;
			int maxCol = horizontal ? board.getCols() - type.getLength() + 1 : board.getCols();

			int r = RANDOM.nextInt(maxRow);
			int c = RANDOM.nextInt(maxCol);

			Coordinate start = new Coordinate(r,c);
			if(board.canPlaceShip(type, start, horizontal)) {
				Ship ship = new Ship(type);
				board.placeShip(ship, start, horizontal);
				return;
			}
			// else loop again until we find a valid position
		}
	}

}
