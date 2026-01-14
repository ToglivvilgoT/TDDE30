package se.liu.viljo690.shapes;

import java.awt.*;

public class Text extends AbstractShape
{
    private int size;
    private String text;

    public int getSize() {
	return size;
    }

    public String getText() {
	return text;
    }

    public Text(final int x, final int y, final int size, final String text, final Color color) {
	super(x, y, color);
	this.size = size;
	this.text = text;
    }

    @Override public void draw(final Graphics g) {
	g.setColor(getColor());
	g.setFont(new Font("serif", Font.PLAIN, getSize()));
	g.drawString(getText(), getX(), getY());
    }

    @Override public String toString() {
	return "Text(" + getX() + ", " + getY() + ", " + size + ", " + text + ", " + getColor() + ")";
    }
}
