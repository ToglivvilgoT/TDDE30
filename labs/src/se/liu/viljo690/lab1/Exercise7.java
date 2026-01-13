package se.liu.viljo690.lab1;

import javax.swing.*;

public class Exercise7
{
    public static int sumFor(int min, int max) {
	int sum = 0;
	for (int i = min; i <= max; i++) {
	    sum += i;
	}
	return sum;
    }

    public static int sumWhile(int min, int max) {
	int sum = 0;
	while (min <= max) {
	    sum += min;
	    min++;
	}
	return sum;
    }

    public static void main(String[] args) {
	final int min = 10;
	final int max = 20;
	String input = JOptionPane.showInputDialog("Please input 'for' or 'while'");
	switch (input) {
	    case "for":
		System.out.println(sumFor(min, max));
	    	break;
	    case "while":
		System.out.println(sumWhile(min, max));
		break;
	    default:
		System.out.println("Invalid input");
	};
    }
}