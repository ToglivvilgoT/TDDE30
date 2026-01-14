package se.liu.viljo690.shapes;

import javax.swing.JComponent;
import java.awt.Graphics;
import java.util.ArrayList;
import java.util.List;

public class DiagramComponent extends JComponent
{
    private List<Shape> shapes;

    public DiagramComponent() {
	this.shapes = new ArrayList<>();
    }

    public void addShape(final Shape shape) {
	shapes.add(shape);
    }

    @Override protected void paintComponent(final Graphics g) {
	for (final Shape shape : shapes) {
	    shape.draw(g);
	}
    }
}
