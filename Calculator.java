import java.util.Scanner;
public class Calculator
{
	public int add(int n1, int n2)
	{
		return n1 + n2;
	}

	public int multiply(int n1, int n2)
	{
		return n1 * n2;
	}

	public int square(int n)
	{
		return n * n;
	}


	public static void main(String[] args)
	{
		Calculator calc = new Calculator();

		int step1 = calc.multiply(3, 4);
		int step2 = calc.multiply(5, 7);
		int step3 = calc.add(step1, step2);
		int step4 = calc.square(step3);

		int step5 = calc.add(4, 7);
		int step6 = calc.add(8, 3);
		int step7 = calc.square(step5);
		int step8 = calc.square(step6);
		int step9 = calc.add(step5, step6);

		System.out.println("Result 1: " + step4);
		System.out.println();
		System.out.println("Result 2: " + step9);
	}
}