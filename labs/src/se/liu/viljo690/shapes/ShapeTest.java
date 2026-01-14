package se.liu.viljo690.shapes;

import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class ShapeTest
{
    public static void main(String[] args) {
	final List<Shape> shapes = new ArrayList<>();
	shapes.add(new Rectangle(0, 10, 40, 100, Color.MAGENTA));
	shapes.add(new Circle(5, 5, 10, Color.RED));
	shapes.add(new Circle(20, 40, 20, Color.BLUE));
	shapes.add(new Circle(100, 200, 100, Color.GREEN));
	shapes.add(new Circle(300, 100, 200, Color.YELLOW));
	shapes.add(new Rectangle(150, 150, 100, 100, Color.ORANGE));
	shapes.add(new Text(50, 50, 24, "This too shall pass", Color.BLACK));

	for (Shape shape : shapes) {
	    //shape.draw();
	}
    }
}
