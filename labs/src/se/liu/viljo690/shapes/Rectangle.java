package se.liu.viljo690.shapes;

import java.awt.*;

public class Rectangle extends AbstractShape
{
    private int width;
    private int height;

    public int getWidth() {
	return width;
    }

    public int getHeight() {
	return height;
    }

    public Rectangle(final int x, final int y, final int width, final int height, final Color color) {
	super(x, y, color);
	if (width < 0 || height < 0) {
	    throw new IllegalArgumentException("width and height must be non-negative, not (width=" + width + ", height=" + height + ")");
	}
	this.width = width;
	this.height = height;
    }

    @Override public void draw(final Graphics g) {
	g.setColor(getColor());
	g.fillRect(getX(), getY(), getWidth(), getHeight());
    }

    @Override public String toString() {
	return "Rectangle(" + x + ", " + y + ", " + width + ", " + height + ", " + color + ")";
    }
}
