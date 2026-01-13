package se.liu.viljo690.tetris;

public class BoardTester
{
    public static void main(String[] args) {
	final Board board = new Board(10, 15);
	board.shuffle();
	final TetrisViewer viewer = new TetrisViewer(board);
	viewer.show();
    }
}
