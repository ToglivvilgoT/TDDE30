package se.liu.viljo690.tetris;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

public class TetrisViewer
{
    private Board board;
    private JFrame frame;
    private TetrisComponent tetrisComponent;

    public TetrisViewer(final Board board) {
	this.board = board;
    }

    public void show() {
	frame = new JFrame("Tetris Viewer");
	frame.setLayout(new BorderLayout());

	tetrisComponent = new TetrisComponent(board);
	board.addBoardListener(tetrisComponent);
	frame.add(tetrisComponent, BorderLayout.CENTER);

	frame.pack();
	frame.setVisible(true);
    }

    private class MoveAction extends AbstractAction
    {
	private Direction direction;

	MoveAction(Direction direction) {
	    this.direction = direction;
	}

	@Override public void actionPerformed(final ActionEvent e) {
	    board.move(direction);
	}
    }

    private class RotateAction extends AbstractAction {
	private RotationDirection direction;

	RotateAction(RotationDirection direction) {
	    this.direction = direction;
	}

	@Override public void actionPerformed(final ActionEvent e) {
	    board.rotate(direction);
	}
    }

    public void setKeyBindings() {
	final String moveLeft = "moveLeft";
	final String moveRight = "moveRight";
	final String moveDown = "moveDown";
	final String rotateCounterClockwise = "rotateCounterClockwise";
	final String rotateClockwise = "rotateClockwise";

	final InputMap inputMap = tetrisComponent.getInputMap();
	inputMap.put(KeyStroke.getKeyStroke("LEFT"), moveLeft);
	inputMap.put(KeyStroke.getKeyStroke("RIGHT"), moveRight);
	inputMap.put(KeyStroke.getKeyStroke("DOWN"), moveDown);
	inputMap.put(KeyStroke.getKeyStroke("UP"), rotateClockwise);


	final ActionMap actionMap = tetrisComponent.getActionMap();
	actionMap.put(moveLeft, new MoveAction(Direction.LEFT));
	actionMap.put(moveRight, new MoveAction(Direction.RIGHT));
	actionMap.put(moveDown, new MoveAction(Direction.DOWN));
	actionMap.put(rotateClockwise, new RotateAction(RotationDirection.CLOCKWISE));
    }
}
