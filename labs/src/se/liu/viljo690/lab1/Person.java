package se.liu.viljo690.lab1;

import java.time.LocalDate;
import java.time.Period;

public class Person
{
    private String name;
    private LocalDate birthDate;

    public Person(final String name, final LocalDate birthDate) {
	this.name = name;
	this.birthDate = birthDate;
    }

    private int getAge() {
	return Period.between(birthDate, LocalDate.now()).getYears();
    }

    @Override public String toString() {
	return "Person{" + "name='" + name + '\'' + ", age=" + getAge() + '}';
    }

    public static void main(String[] args) {
	Person alice = new Person("Alice", LocalDate.of(2000, 3, 14));
	System.out.println(alice);

	Person bob = new Person("Bob", LocalDate.of(2012, 6, 28));
	System.out.println(bob);
    }
}
