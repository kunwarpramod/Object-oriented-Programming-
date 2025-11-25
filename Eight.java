package workshop_1;
import java.util.Scanner;
public class Eight {
	public static void main(String[] args) {
		System.out.println("Enter the first number :");
		Scanner sc = new Scanner(System.in);
		int a = sc.nextInt();
		System.out.println("Enter the Second number :");
		Scanner tc = new Scanner(System.in);
		int b = tc.nextInt();
		int sum = a +b;
		int difference = a -b ;
		int mul = a*b ;
		int div = a/b ;
		System.out.println("The sum of two numbers is :"+ sum );
		System.out.println("The difference of two numbers is :"+ difference );
		System.out.println("The multiplication of two numbers is :"+ mul );
		System.out.println("The division of two numbers is :"+div);
		
		
	}
}
