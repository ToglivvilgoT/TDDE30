package se.liu.viljo690.lab3;

import se.liu.viljo690.lab1.Person;

import java.util.ArrayList;
import java.util.List;

public class Stack extends ListManipulator
{

    public void push(final Person person) {
	elements.add(person);
    }

    public Person pop() {
	return elements.removeLast();
    }
}
