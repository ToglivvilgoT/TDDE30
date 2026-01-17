package se.liu.viljo690.tetris;

import java.util.Random;

public enum SquareType
{
    EMPTY, I, O, T, S, Z, J, L, OUTSIDE;

    public static void main(String[] args) {
	Random rnd = new Random();
	SquareType[] squareTypes = SquareType.values();

	for (int i = 0; i < 25; i++) {
	    final int randomIndex = rnd.nextInt(squareTypes.length);
	    final SquareType squareType = squareTypes[randomIndex];

	    System.out.println(squareType);
	}
    }
}
