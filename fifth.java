package workshop_1;
import java.util.Scanner;
public class fifth {
	public static void main(String[] args) {
		System.out.println("Enter the length of a square in cm");
		Scanner sc = new Scanner(System.in);
		 int length = sc.nextInt(); 
		 int area = length*length;
		System.out.println("The area of the square is:"+area+"cm^2");
		
	}
}
