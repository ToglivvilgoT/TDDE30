package se.liu.viljo690.lab3;

import se.liu.viljo690.lab1.Person;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class TestCollections
{
    public static void main(String[] args) {
	List<Person> people = new ArrayList<>();
	people.add(new Person("Alice", LocalDate.of(2000, 1, 1)));
	people.add(new Person("Bob", LocalDate.of(2001, 2, 10)));
	people.add(new Person("Charlie", LocalDate.of(2002, 3, 11)));
	people.add(new Person("Delfi", LocalDate.of(2003, 4, 21)));
	people.add(new Person("Erike", LocalDate.of(2004, 5, 25)));

	Stack stack = new Stack();
	Queue queue = new Queue();

	for (Person person : people) {
	    stack.push(person);
	    queue.enqueue(person);
	}

	while (!stack.isEmpty()) {
	    System.out.println(stack.pop());
	}

	while (!queue.isEmpty()) {
	    System.out.println(queue.dequeue());
	}
    }
}
