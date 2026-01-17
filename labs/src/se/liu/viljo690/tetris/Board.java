package se.liu.viljo690.tetris;

import java.awt.Point;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;

public class Board
{
    private SquareType[][] squares;
    private int width;
    private int height;
    private Poly falling;
    private Point fallingPosition;
    private List<BoardListener> listeners = new ArrayList<>();
    private boolean gameIsOver = false;

    private final static Random RND = new Random();
    private final static TetrominoMaker TETROMINO_MAKER = new TetrominoMaker();
    private final static int MARGIN = 3;

    public int getWidth() {
	return width;
    }

    public int getHeight() {
	return height;
    }

    private boolean isFallingValid() {
	return falling != null && fallingPosition != null;
    }

    private boolean isMovingValid() {
	return isFallingValid() && !gameIsOver;
    }

    private void fillBoardOutside() {
	for (SquareType[] row : squares) {
	    Arrays.fill(row, SquareType.OUTSIDE);
	}
    }

    private void fillBoardInside() {
	for (int y = MARGIN; y < height + MARGIN; y++) {
	    for (int x = MARGIN; x < width + MARGIN; x++) {
		squares[y][x] = SquareType.EMPTY;
	    }
	}
    }

    private void clearBoard() {
	fillBoardOutside();
	fillBoardInside();
    }

    public Board(final int width, final int height) {
	this.width = width;
	this.height = height;
	squares = new SquareType[height + MARGIN * 2][width + MARGIN * 2];
	clearBoard();
	generateFalling();
    }

    public void addBoardListener(final BoardListener boardListener) {
	listeners.add(boardListener);
    }

    private void notifyListeners() {
	for (final BoardListener listener : listeners) {
	    listener.boardChanged();
	}
    }

    public SquareType getSquareTypeAt(int x, int y) {
	return squares[y + MARGIN][x + MARGIN];
    }

    private void setSquareTypeAt(int x, int y, SquareType squareType) {
	squares[y + MARGIN][x + MARGIN] = squareType;
    }

    private boolean isInRange(int n, int min, int max) {
	return n >= min && n < max;
    }

    private SquareType getFallingSquareTypeAt(int x, int y) {
	if (!isFallingValid()) {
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
		setSquareTypeAt(x, y, squareTypes[RND.nextInt(squareTypes.length)]);
	    }
	}
	notifyListeners();
    }

    private void generateFalling() {
	falling = TETROMINO_MAKER.getPoly(RND.nextInt(TETROMINO_MAKER.getNumberOfTypes()));
	fallingPosition = new Point((getWidth() - falling.getWidth()) / 2, 0);
	if (hasCollision()) {
	    gameIsOver = true;
	}
    }

    private boolean isRowFull(final int y) {
	for (int x = 0; x < getWidth(); x++) {
	    if (getSquareTypeAt(x, y) == SquareType.EMPTY) {
		return false;
	    }
	}
	return true;
    }

    private void clearTopRow() {
	for (int x = 0; x < getWidth(); x++) {
	    setSquareTypeAt(x, 0, SquareType.EMPTY);
	}
    }

    private void moveRowsDown(int y) {
	for (; y >= 0; y--) {
	    for (int x = 0; x < getWidth(); x++) {
		setSquareTypeAt(x, y + 1, getSquareTypeAt(x, y));
	    }
	}
    }

    private void clearRows() {
	for (int y = 0; y < getHeight(); y++) {
	    if (isRowFull(y)) {
		moveRowsDown(y - 1);
		clearTopRow();
	    }
	}
    }

    private void insertFalling() {
	for (int y = 0; y < falling.getHeight(); y++) {
	    for (int x = 0; x < falling.getWidth(); x++) {
		final SquareType squareType = falling.getSquareTypeAt(x, y);
		if (squareType != SquareType.EMPTY) {
		    setSquareTypeAt(x + fallingPosition.x, y + fallingPosition.y, squareType);
		}
	    }
	}
	falling = null;
	fallingPosition = null;
	clearRows();
    }

    private boolean hasCollision() {
	for (int y = 0; y < falling.getHeight(); y++) {
	    for (int x = 0; x < falling.getWidth(); x++) {
		final boolean fallingIsSolid = falling.getSquareTypeAt(x, y) != SquareType.EMPTY;
		final boolean boardIsSolid = getSquareTypeAt(fallingPosition.x + x, fallingPosition.y + y) != SquareType.EMPTY;
		if (fallingIsSolid && boardIsSolid) {
		    return true;
		}
	    }
	}
	return false;
    }

    public void rotate(RotationDirection direction) {
	if (!isMovingValid()) {
	    return;
	}
	falling.rotate(direction);
	if (hasCollision()) {
	    falling.rotateBack(direction);
	}
	else {
	    notifyListeners();
	}
    }

    private void tryMoveSidewaysWithCollision(Direction direction) {
	if (!(direction == Direction.LEFT || direction == Direction.RIGHT)) {
	    throw new IllegalArgumentException("Direction must be LEFT or RIGHT");
	}
	final int dx = direction == Direction.LEFT ? -1 : 1;
	fallingPosition.x += dx;
	if (hasCollision()) {
	    fallingPosition.x -= dx;
	}
	else {
	    notifyListeners();
	}
    }

    public void move(Direction direction) {
	if (!isMovingValid()) {
	    return;
	}
	if (direction == Direction.DOWN) {
	    dropFalling();
	}
	else {
	    tryMoveSidewaysWithCollision(direction);
	}
    }

    private void dropFalling() {
	fallingPosition.y++;
	if (hasCollision()) {
	    fallingPosition.y--;
	    insertFalling();
	}
	else {
	    notifyListeners();
	}
    }

    public void tick() {
	if (gameIsOver) {
	    return;
	}
	if (isFallingValid()) {
	    dropFalling();
	}
	else {
	    generateFalling();
	    notifyListeners();
	}
    }

    public static void main(String[] args) {
	new Board(4, 4);
	new Board(3, 7);
	new Board(8, 2);
	new Board(0, 0);
    }
}
