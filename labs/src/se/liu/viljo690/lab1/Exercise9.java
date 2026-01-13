package se.liu.viljo690.lab1;

import javax.swing.*;

public class Exercise9
{
    private static double findRoot(double x) {
	double guess = x;
	for (int i = 0; i < 10; i++) {
	    guess -= (guess * guess - x) / (2 * guess);
	}
	return guess;
    }

    public static void main(String[] args) {
	String x = JOptionPane.showInputDialog("Please input a value");
	double root = findRoot(Double.parseDouble(x));
	System.out.println("Root: " + root + ", root squared: " + root * root);
    }
}
