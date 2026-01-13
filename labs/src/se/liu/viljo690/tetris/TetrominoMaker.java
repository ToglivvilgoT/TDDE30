package se.liu.viljo690.tetris;

public class TetrominoMaker
{
    public int getNumberOfTypes() {
	return 7;
    }

    private SquareType[][] getIShape() {
	return new SquareType[][] {
		{SquareType.EMPTY, SquareType.EMPTY, SquareType.EMPTY, SquareType.EMPTY},
		{SquareType.I, SquareType.I, SquareType.I, SquareType.I},
		{SquareType.EMPTY, SquareType.EMPTY, SquareType.EMPTY, SquareType.EMPTY},
		{SquareType.EMPTY, SquareType.EMPTY, SquareType.EMPTY, SquareType.EMPTY},
	};
    }

    private SquareType[][] getJShape() {
	return new SquareType[][] {
		{SquareType.J, SquareType.EMPTY, SquareType.EMPTY},
		{SquareType.J, SquareType.J, SquareType.J},
		{SquareType.EMPTY, SquareType.EMPTY, SquareType.EMPTY},
	};
    }

    private SquareType[][] getLShape() {
	return new SquareType[][] {
		{SquareType.EMPTY, SquareType.EMPTY, SquareType.L},
		{SquareType.L, SquareType.L, SquareType.L},
		{SquareType.EMPTY, SquareType.EMPTY, SquareType.EMPTY},
	};
    }

    private SquareType[][] getOShape() {
	return new SquareType[][] {
		{SquareType.O, SquareType.O},
		{SquareType.O, SquareType.O},
	};
    }

    private SquareType[][] getSShape() {
	return new SquareType[][] {
		{SquareType.EMPTY, SquareType.S, SquareType.S},
		{SquareType.S, SquareType.S, SquareType.EMPTY},
		{SquareType.EMPTY, SquareType.EMPTY, SquareType.EMPTY},
	};
    }

    private SquareType[][] getTShape() {
	return new SquareType[][] {
		{SquareType.T, SquareType.T, SquareType.T},
		{SquareType.EMPTY, SquareType.T, SquareType.EMPTY},
		{SquareType.EMPTY, SquareType.EMPTY, SquareType.EMPTY},
	};
    }

    private SquareType[][] getZShape() {
	return new SquareType[][] {
		{SquareType.Z, SquareType.Z, SquareType.EMPTY},
		{SquareType.EMPTY, SquareType.Z, SquareType.Z},
		{SquareType.EMPTY, SquareType.EMPTY, SquareType.EMPTY},
	};
    }

    public Poly getPoly(int n) {
	return switch(n) {
	    case 0 -> new Poly(getIShape());
	    case 1 -> new Poly(getJShape());
	    case 2 -> new Poly(getLShape());
	    case 3 -> new Poly(getOShape());
	    case 4 -> new Poly(getSShape());
	    case 5 -> new Poly(getTShape());
	    case 6 -> new Poly(getZShape());
	    default -> throw new IllegalArgumentException("Invalid index: " + n);
	};
    }
}
