package workshop_1;
import java.util.Scanner;
/* 7.	Write a Java program that calculates the simple interest on a loan. Prompt the user to enter the principal amount, the rate of interest, and the time period. Calculate and display the interest amount as a double.*/
public class Seventh {
	public static void main(String[] args) {

		System.out.println("Enter the principle amount");
		Scanner sc = new Scanner(System.in);
		int p = sc.nextInt();
		System.out.println("Enter the Time :");
		Scanner ms = new Scanner(System.in);
		int t = ms.nextInt();
		System.out.println("Enter the Rate");
		Scanner ts = new Scanner(System.in);
		int r = ts.nextInt();
		double interest = (p*t*r)/100;
		System.out.println("The Total interest is "+ interest);
		
		
		
	}
				
}
