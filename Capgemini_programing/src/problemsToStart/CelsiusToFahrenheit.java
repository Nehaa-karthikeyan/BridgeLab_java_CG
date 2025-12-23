package problemsToStart;

import java.util.Scanner;

public class CelsiusToFahrenheit {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the temperature in celsius");
		int cels=sc.nextInt();
		int farh=(cels*9/5)+32;
		System.out.println("The convertion temp to farhenheit is "+ farh);

	}

}
