package se.liu.viljo690.calendar;

import java.util.ArrayList;
import java.util.List;

public class Cal
{
    private List<Appointment> appointments;

    public Cal() {
	this.appointments = new ArrayList<>();
    }

    public void show() {
	for (Appointment appointment : appointments) {
	    System.out.println(appointment);
	}
    }

    public void book(int year, String month, int day, int startHour, int startMinute, int endHour, int endMinute, String subject) {
	// validate the time span
	if (startHour < 0 || startHour >= 24) {
	    throw new IllegalArgumentException("Start hour must be between 0 and 24");
	}
	else if (startMinute < 0 || startMinute >= 60) {
	    throw new IllegalArgumentException("Start minute must be between 0 and 60");
	}
	else if (endHour < 0 || endHour >= 24) {
	    throw new IllegalArgumentException("End hour must be between 0 and 24");
	}
	else if (endMinute < 0 || endMinute >= 60) {
	    throw new IllegalArgumentException("End minute must be between 0 and 60");
	}

	TimePoint start = new TimePoint(startHour, startMinute);
	TimePoint end = new TimePoint(endHour, endMinute);

	if (start.compareTo(end) >= 0) {
	    throw new IllegalArgumentException("Start must be before end");
	}

	TimeSpan timeSpan = new TimeSpan(start, end);

	// validate the date
	if (year <= 1970) {
	    throw new IllegalArgumentException("Year must be greater than 1970");
	}

	int monthNumber = Month.getNumberOfMonth(month);
	int daysInMonth = Month.getDaysInMonth(month);

	if (monthNumber == -1 || daysInMonth == -1) {
	    throw new IllegalArgumentException("Month must be a valid month, not: '" + month + "'");
	}

	Month mon = new Month(month, monthNumber, daysInMonth);

	if (day <= 0 || day > mon.getDays()) {
	    throw new IllegalArgumentException("Day must be in the month");
	}

	SimpleDate date = new SimpleDate(year, mon, day);

	Appointment appointment = new Appointment(subject, date, timeSpan);
	appointments.add(appointment);
    }

    public static void main(String[] args) {
	Cal cal = new Cal();

	System.out.println("Print empty calendar:");
	cal.show();

	System.out.println("Print with one appointment:");
	cal.book(1990, "january", 5, 12, 0, 13, 30, "Lunch");
	cal.show();

	System.out.println("Print with 5 appointments:");
	cal.book(2005, "january", 15, 8, 30, 10, 10, "Breakfast");
	cal.book(2007, "february", 25, 17, 15, 17, 30, "Dinner");
	cal.book(2020, "march", 17, 13, 45, 17, 0, "Dancing");
	cal.book(1980, "june", 2, 10, 10, 12, 35, "Driving");
	cal.show();

    }
}
