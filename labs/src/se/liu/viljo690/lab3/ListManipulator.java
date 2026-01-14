package se.liu.viljo690.lab3;

import se.liu.viljo690.lab1.Person;

import java.util.ArrayList;
import java.util.List;

public class ListManipulator
{
    protected List<Person> elements = new ArrayList<>();

    public int size() {
	return elements.size();
    }

    public boolean isEmpty() {
	return elements.isEmpty();
    }

    public void clear() {
	elements.clear();
    }

    public boolean contains(final Person person) {
	return elements.contains(person);
    }
}
