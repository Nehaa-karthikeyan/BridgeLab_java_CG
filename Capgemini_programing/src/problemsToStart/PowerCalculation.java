package problemsToStart;

import java.util.Scanner;

public class PowerCalculation {

		public static void main(String[] args) {
			Scanner sc=new Scanner(System.in);
			System.out.println("Enter the base");
			double b=sc.nextDouble();
			System.out.println("Enter the exponent");
			double exp=sc.nextDouble();
			double power=Math.pow(b, exp);
			System.out.println("the power is "+ power);
	}
}
