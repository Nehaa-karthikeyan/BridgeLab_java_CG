package problemsToStart;

import java.util.Scanner;

public class Average {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the num1");
		int a=sc.nextInt();
		System.out.println("Enter the num2");
		int b=sc.nextInt();
		System.out.println("Enter the num3");
		int c=sc.nextInt();
		double average=a+b+c/100;
		System.out.println("the average is "+ average);
	}
}
