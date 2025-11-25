package workshop_1;
//prompt the user to enter the radius and find the area of the circle in double 
import java.util.Scanner;
public class Nine {
	 public static void main(String [ ] args ) {
		 System.out.println("Enter the radius of a circle :");
		 Scanner sc = new Scanner(System.in) ;
		 int radius  = sc.nextInt();
		 double pi =3.14;
		 double area  = pi*radius*radius ;
		 System.out.println("The are of a circle is :"+ area);
		 
		 
	 }
}
