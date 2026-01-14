package se.liu.viljo690.shapes;

import java.awt.*;

public interface Shape
{
    int getX();

    int getY();

    Color getColor();

    public void draw(final Graphics g);
}
