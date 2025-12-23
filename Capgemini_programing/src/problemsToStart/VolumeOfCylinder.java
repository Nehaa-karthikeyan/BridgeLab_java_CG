package problemsToStart;

import java.util.Scanner;

public class VolumeOfCylinder {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the radius");
		int radius=sc.nextInt();
		System.out.println("Enter the height");
		int h=sc.nextInt();
		double area=3.14*radius*radius*h;
		System.out.println("the area is "+ area);

	}

}
