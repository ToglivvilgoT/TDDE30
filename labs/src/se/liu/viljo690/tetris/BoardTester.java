package se.liu.viljo690.tetris;

import javax.swing.*;
import java.awt.event.ActionEvent;

public class BoardTester
{
    public static void main(String[] args) {
	final Board board = new Board(10, 15);
	final TetrisViewer viewer = new TetrisViewer(board);
	viewer.show();
	viewer.setKeyBindings();
	final Action shuffleBoard = new AbstractAction() {
	    @Override public void actionPerformed(final ActionEvent e) {
		board.tick();
	    }
	};
	final Timer timer = new Timer(1000, shuffleBoard);
	timer.start();
	while(true);
    }
}
