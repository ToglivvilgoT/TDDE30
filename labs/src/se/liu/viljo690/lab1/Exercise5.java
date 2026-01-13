package se.liu.viljo690.lab1;

public class Exercise5
{
    public static void main(String[] args) {
	// 13-fakultet ger första misstaget
	for (int i = 0; i < 20; i+=1) {
	    System.out.println(i + "-fakultet: " + factorial(i));
	}
    }

    /**
     * Calculates f! given f.
     * @param f
     * @return f!
     */
    private static int factorial(int f) {
	int result = 1;
	for (int i = 1; i <= f; i += 1) {
	    result *= i;
	}
	return result;
    }
}