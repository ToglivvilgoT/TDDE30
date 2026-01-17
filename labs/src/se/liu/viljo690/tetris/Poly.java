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

    private void rotateClockwise() {
	SquareType[][] newShape = new SquareType[getHeight()][getWidth()];

	for (int y = 0; y < getHeight(); y++) {
	    for (int x = 0; x < getWidth(); x++){
		newShape[x][getHeight()-1-y] = shape[y][x];
	    }
	}

	shape = newShape;
    }

    private void rotateCounterClockwise() {
	rotateClockwise();
	rotateClockwise();
	rotateClockwise();
    }

    /// Rotate the poly in the provided direction.
    public void rotate(RotationDirection direction) {
	if (direction == RotationDirection.CLOCKWISE) {
	    rotateClockwise();
	}
	else if (direction == RotationDirection.COUNTERCLOCKWISE) {
	    rotateCounterClockwise();
	}
    }

    ///  Rotate the poly in the oposite direction to what is provided.
    public void rotateBack(RotationDirection direction) {
	if (direction == RotationDirection.CLOCKWISE) {
	    rotateCounterClockwise();
	}
	else if (direction == RotationDirection.COUNTERCLOCKWISE) {
	    rotateClockwise();
	}
    }
}
