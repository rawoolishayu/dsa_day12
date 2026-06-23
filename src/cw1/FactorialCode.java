package cw1;
import java.util.Scanner;

public class FactorialCode {
	public static void main(String args[]) {
		try (Scanner sc = new Scanner(System.in)) {
			int num = 0;
			System.out.print("Enter a number: ");
			num = sc.nextInt();
			int fact = 1;
			for (int i = 1;i<=num;i++) {
				if (num==0)
					fact = 1;
				fact *= i;
			}
			System.out.print("Factorial of number: "+fact);
		}
	}
}
