package se.liu.viljo690.shapes;

import java.awt.*;

public class Circle extends AbstractShape
{
    private int radius;

    public int getRadius() {
	return radius;
    }

    public Circle(final int x, final int y, final int radius, final Color color) {
	super(x, y, color);
	if (radius < 0) {
	    throw new IllegalArgumentException("radius cannot be negative");
	}
	this.radius = radius;
    }

    @Override public void draw(final Graphics g) {
	g.setColor(getColor());
	g.fillOval(getX(), getY(), getRadius(), getRadius());
    }

    @Override public String toString() {
	return "Circle(" + x + ", " + y + ", " + radius + ", " + color + ")";
    }
}
