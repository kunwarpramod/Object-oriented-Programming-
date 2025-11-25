package workshop_1;
/*6.	Create a Java program that converts a temperature in celsius Prompt the user to enter the temperature in Celsius, perform the conversion using the formula (F = C * 9/5 + 32), and display the result as a double.

 */
import java.util.Scanner;
public class Sixth {
			public static void main(String[] args) {
				System.out.println("Enter the temperature in celsius:");
				 Scanner sc = new Scanner(System.in);
				 int c = sc.nextInt();
				 double f = c*9/5 +32;
				 System.out.println("The fahrenheit of the temperature"+ c +"is "+f );
				 
			}
}
