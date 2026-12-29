package Assignments_GSI;

import java.util.Scanner;

public class calci_userinput {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter your first number : ");
		int num1 = sc.nextInt();
		System.out.println("Enter your second number: ");
		int num2 = sc.nextInt();
		System.out.println("Enter the operator on which you want to perform operation");
		char operator = sc.next().charAt(0);
		
		switch(operator) {
		case '+':
			System.out.println("The addition of 2 numbers is " + ( num1+num2));
			break;
		case '-':
			System.out.println("The substraction of 2 numbers is " + ( num1-num2));
			break;
		case '*':
			System.out.println("The multiplication of 2 numbers is " + ( num1*num2));
			break;
		case '/':
			System.out.println("The division of 2 numbers is " + ( num1/num2));
			break;
		case '%':
			System.out.println("The modulous of 2 numbers is " + ( num1%num2));
			break;
		default :
			System.out.println("Invalid operator");
			
		}
	}

}
