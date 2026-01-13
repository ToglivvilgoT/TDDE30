package se.liu.viljo690.lab1;

public class Exercise6
{
    public static boolean isPrime(int n) {
	for (int i = 2; i < n; i++) {
	    final int rest = n % i;
	    if (rest == 0) {
		return false;
	    }
	}
	return true;
    }

    public static void main(String[] args) {
	for (int i = 2; i <= 100; i++) {
	    if (isPrime(i)) {
		System.out.println(i);
	    }
	}
    }
}
