package calc;

import java.util.Scanner;

//Write a simple java console application that performs basic arithmetic operations
// (addition, subtraction, multiplication, division).

public class Calculator {

	public static int addition(int a, int b) {
		/* 'Addition of given number is : '  */
		int sum = a + b;
		return  sum;
	}
	public static int subtraction(int a , int b) {
		int subtract = a - b;
		return subtract;
	}
	
	public static int multiplication(int a , int b) {
		int multiply = a * b;
		return multiply;
	}
	
	public static int division(int a , int b) {
		int div = 0;
		if(b == 0) {
			System.out.println("Division by zero error ");
			}
		else {
		div = a / b;
		}
		return div;
	}
	
	//Main Driver method
	public static void main(String args[]) {
		
		/*Taking input from user*/
		//creating Scanner class object to take input from user through commandLine.
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter the operation (add, subtract, multiply, divide) to be performed :");
		String operation = sc.nextLine();
		
		System.out.println("Enter first number :");
		int numberOne = sc.nextInt();
		
		System.out.println("Enter second number :");
		int numberTwo = sc.nextInt();
		
		if(operation.equals("add")) {
			//addition operation
			System.out.println("Addition value : " + addition(numberOne,numberTwo));
		}
		
		else if(operation.equals("subtract")) {
			//subtraction operation
			System.out.println("Subtracted value : "+ subtraction(numberOne, numberTwo));
		}
		
		else if(operation.equals("multiply")) {
		//multiplication operation
		System.out.println("Muliplicated value : " + multiplication(numberOne, numberTwo));
		}
		
		else if(operation.equals("divide")) {
			//division operation
			System.out.println("Division value : "+ division(numberOne, numberTwo));
			
		}
		
		sc.close();
		
	}
}
