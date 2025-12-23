package problemsToStart;

import java.util.Scanner;

public class AreaOfRectangle {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the length");
		int len=sc.nextInt();
		System.out.println("Enter the width");
		int b=sc.nextInt();
		double area=2*(len+b);
		System.out.println("the area is "+ area);
	}
}
