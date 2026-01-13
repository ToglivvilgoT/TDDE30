package se.liu.viljo690.calendar;

public class TimePoint
{
    private int hour;
    private int minute;

    public int getHour() {
	return hour;
    }

    public int getMinute() {
	return minute;
    }

    public TimePoint(final int hour, final int minute) {
	this.hour = hour;
	this.minute = minute;
    }

    public int compareTo(TimePoint other) {
	int hourComparison = Integer.compare(this.getHour(), other.getHour());
	if (hourComparison == 0) {
	    return Integer.compare(this.minute, other.minute);
	} else {
	    return hourComparison;
	}
    }

    @Override public String toString() {
	return String.format("%02d:%02d", hour, minute);
    }
}
