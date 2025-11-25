package workshop_1;
import java.util.Scanner;
public class Ten {
	 public static void main(String[ ] args) {
		 System.out.println("Enter the price of a material:");
		 Scanner sc = new Scanner(System.in);
		 int price  = sc.nextInt();
		 System.out.println("Enter the quantity of a material:");
		 Scanner tc = new Scanner(System.in);
		 int quantity = tc.nextInt();
		 double total = price * quantity;
		 System.out.println("The total amount added is :"+ total);
		 
	 }
}
