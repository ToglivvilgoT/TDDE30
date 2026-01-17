package se.liu.viljo690.tetris;

public class BoardToTextConverter
{
    public String convertToText(Board board) {
	StringBuilder text = new StringBuilder();
	for (int y = 0; y < board.getHeight(); y++) {
	    for (int x = 0; x < board.getWidth(); x++) {
		text.append(switch (board.getVisibleSquareTypeAt(x, y)) {
		    case EMPTY -> ' ';
		    case I -> 'I';
		    case J -> 'J';
		    case O -> 'O';
		    case L -> 'L';
		    case S -> 'S';
		    case T -> 'T';
		    case Z -> 'Z';
		    case OUTSIDE -> '.';
		});
	    }
	    text.append('\n');
	}
	return text.toString();
    }
}
