package se.liu.viljo690.tetris;

import java.awt.Point;
import java.util.Random;

public class Board
{
    private SquareType[][] squares;
    private int width;
    private int height;
    private Poly falling;
    private Point fallingPosition;
    private final static Random RND = new Random();

    public int getWidth() {
	return width;
    }

    public int getHeight() {
	return height;
    }

    public Poly getFalling() {
	return falling;
    }

    public Point getFallingPosition() {
	return fallingPosition;
    }

    public Board(final int width, final int height) {
	this.width = width;
	this.height = height;
	squares = new SquareType[height][width];
	for (int y = 0; y < height; y++) {
	    for (int x = 0; x < width; x++) {
		squares[y][x] = SquareType.EMPTY;
	    }
	}
	final TetrominoMaker tetrominoMaker = new TetrominoMaker();
	falling = tetrominoMaker.getPoly(RND.nextInt(tetrominoMaker.getNumberOfTypes()));
	fallingPosition = new Point((getWidth() - falling.getWidth()) / 2, 0);
    }

    public SquareType getSquareTypeAt(int x, int y) {
	return squares[y][x];
    }

    private boolean isInRange(int n, int min, int max) {
	return n >= min && n < max;
    }

    private SquareType getFallingSquareTypeAt(int x, int y) {
	if (falling == null || fallingPosition == null) {
	    return SquareType.EMPTY;
	}
	if (!isInRange(x, fallingPosition.x, fallingPosition.x + falling.getWidth())) {
	    return SquareType.EMPTY;
	}
	if (!isInRange(y, fallingPosition.y, fallingPosition.y + falling.getHeight())) {
	    return SquareType.EMPTY;
	}
	final int fallingX = x - fallingPosition.x;
	final int fallingY = y - fallingPosition.y;
	return falling.getSquareTypeAt(fallingX, fallingY);
    }

    public SquareType getVisibleSquareTypeAt(int x, int y) {
	final SquareType fallingSquareType = getFallingSquareTypeAt(x, y);
	if (fallingSquareType == SquareType.EMPTY) {
	    return getSquareTypeAt(x, y);
	}
	else {
	    return fallingSquareType;
	}
    }

    public void shuffle() {
	final SquareType[] squareTypes = SquareType.values();
	for (int y = 0; y < getHeight(); y++) {
	    for (int x = 0; x < getWidth(); x++) {
		squares[y][x] = squareTypes[RND.nextInt(squareTypes.length)];
	    }
	}
    }

    public static void main(String[] args) {
	new Board(4, 4);
	new Board(3, 7);
	new Board(8, 2);
	new Board(0, 0);
    }
}
