package se.liu.viljo690.lab1;

public class Exercise10
{
    public static void main(String[] args) {
	System.out.println("With float:");
	int number = 16777216;
	System.out.println(number);
	float decimal = number;
	System.out.println(decimal);
	int integerAgain = (int)decimal;
	System.out.println(integerAgain + "\n");

	number = 16777217;
	System.out.println(number);
	decimal = number;
	System.out.println(decimal);
	integerAgain = (int)decimal;
	System.out.println(integerAgain);

	System.out.println("With double:");
	number = 16777216;
	System.out.println(number);
	double decimalDouble = number;
	System.out.println(decimalDouble);
	integerAgain = (int)decimalDouble;
	System.out.println(integerAgain + "\n");

	number = 16777217;
	System.out.println(number);
	decimalDouble = number;
	System.out.println(decimalDouble);
	integerAgain = (int)decimalDouble;
	System.out.println(integerAgain);

	System.out.println("With int:");
	int big = 2147483647;
	System.out.println(big);
	int bigger = big + 1;
	System.out.println(bigger);

	System.out.println("With bigger long:");
	big = 2147483647;
	System.out.println(big);
	long biggerLong = big + 1;
	System.out.println(biggerLong);

	System.out.println("With +1L");
	big = 2147483647;
	System.out.println(big);
	biggerLong = big + 1L;
	System.out.println(biggerLong);

	System.out.println("With (long) cast");
	big = 2147483647;
	System.out.println(big);
	biggerLong = (long)big + 1;
	System.out.println(biggerLong);
    }
}
