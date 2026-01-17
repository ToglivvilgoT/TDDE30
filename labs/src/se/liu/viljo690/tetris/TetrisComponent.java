package se.liu.viljo690.tetris;

import javax.swing.*;
import java.awt.*;
import java.util.EnumMap;

public class TetrisComponent extends JComponent implements BoardListener
{
    private Board board;
    private final static EnumMap<SquareType, Color> SQUARE_COLORS = createColorMap();

    public TetrisComponent(final Board board) {
	this.board = board;
    }

    private static EnumMap<SquareType, Color> createColorMap() {
	EnumMap<SquareType, Color> map = new EnumMap<>(SquareType.class);
	map.put(SquareType.EMPTY, Color.WHITE);
	map.put(SquareType.I, Color.CYAN);
	map.put(SquareType.J, Color.BLUE);
	map.put(SquareType.L, Color.ORANGE);
	map.put(SquareType.O, Color.YELLOW);
	map.put(SquareType.S, Color.GREEN);
	map.put(SquareType.Z, Color.RED);
	map.put(SquareType.T, Color.MAGENTA);
	return map;
    }

    @Override public Dimension getPreferredSize() {
	final int preferedTileSize = 32;
	return new Dimension(board.getWidth() * preferedTileSize, board.getHeight() * preferedTileSize);
    }

    private void paintSquare(final int x, final int y, final int size, final Color color, final Graphics2D g) {
	g.setColor(color);
	final int padding = 1;
	g.fillRect(x * size, y * size, size - padding, size - padding);
    }

    @Override protected void paintComponent(Graphics g) {
	super.paintComponent(g);
	final Graphics2D g2d = (Graphics2D) g;

	final Dimension dimension = getSize();
	final int blockWidth = dimension.width / board.getWidth();
	final int blockHeight = dimension.height / board.getHeight();
	final int size = Math.min(blockWidth, blockHeight);

	for (int y = 0; y < board.getHeight(); y++) {
	    for (int x = 0; x < board.getWidth(); x++) {
		final SquareType squareType = board.getVisibleSquareTypeAt(x, y);
		final Color color = SQUARE_COLORS.get(squareType);
		paintSquare(x, y, size, color, g2d);
	    }
	}
    }

    @Override public void boardChanged() {
	repaint();
    }
}
