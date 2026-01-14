package se.liu.viljo690.lab3;

import se.liu.viljo690.lab1.Person;

import java.util.ArrayList;
import java.util.List;

public class Queue extends ListManipulator
{
    public void enqueue(final Person person) {
	elements.add(person);
    }

    public Person dequeue() {
	return elements.removeFirst();
    }
}
