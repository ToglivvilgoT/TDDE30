package se.liu.viljo690.tetris;

public class Poly
{
    private SquareType[][] shape;

    public Poly(final SquareType[][] shape) {
	this.shape = shape;
    }

    public int getWidth() {
	return shape[0].length;
    }

    public int getHeight() {
	return shape.length;
    }

    public SquareType getSquareTypeAt(final int x, final int y) {
	return shape[y][x];
    }
}
