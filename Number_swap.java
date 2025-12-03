import java.lang.*;
class problem10{
	public static void main(String args []){
		int a = 10;
		int b = 20;
		System.out.println("Value of a : " + a);
		System.out.println("Value of b : " + b);
		int temp = a+b;
		a = temp - a;
		b = temp - b;
		System.out.println("Value of a : " + a);
		System.out.println("Value of b : " + b);
}}


		