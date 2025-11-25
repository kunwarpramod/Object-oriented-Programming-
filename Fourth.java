package workshop_1;
//write a program to calculate the area of a triangle using heron's formula 
public class Fourth {
		public static void main(String[] args) {
			int a = 3 ;
			int b = 4;
			int c = 5;
			int s = (a+b+c)/2;
			int area = (s*(s-a)*(s-b)*(s-c))*1/2;
			System.out.println("The area of a triangle using heron's formula is " + area);
		}
}
