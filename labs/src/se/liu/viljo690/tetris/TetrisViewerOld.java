package se.liu.viljo690.tetris;

import javax.swing.*;
import java.awt.*;

public class TetrisViewerOld
{
    private Board board;
    private JFrame frame;

    public TetrisViewerOld(final Board board) {
	this.board = board;
    }

    public void show() {
	frame = new JFrame("Tetris Viewer");
	frame.setLayout(new BorderLayout());

	JTextArea textArea = new JTextArea(board.getHeight(), board.getWidth());
	textArea.setFont(new Font("Monospaced", Font.PLAIN, 20));
	textArea.setText(new BoardToTextConverter().convertToText(board));
	textArea.setEditable(false);
	frame.add(textArea, BorderLayout.CENTER);

	frame.pack();
	frame.setVisible(true);
    }
}
