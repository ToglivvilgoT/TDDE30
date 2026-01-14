package se.liu.viljo690.shapes;

import java.awt.Color;
import java.util.ArrayList;
import java.util.List;

public class CircleTest
{
    public static void main(String[] args) {
	final List<Circle> circles = new ArrayList<>();
	circles.add(new Circle(5, 5, 10, Color.RED));
	circles.add(new Circle(20, 40, 20, Color.BLUE));
	circles.add(new Circle(100, 200, 100, Color.GREEN));
	circles.add(new Circle(300, 100, 200, Color.YELLOW));

	for (Circle circle : circles) {
	    System.out.println(circle.getX() + " " + circle.getY());
	}
    }
}
