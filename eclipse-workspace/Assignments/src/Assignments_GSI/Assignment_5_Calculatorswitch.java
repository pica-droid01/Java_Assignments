package Assignments_GSI;

public class Assignment_5_Calculatorswitch {
public static void main(String[] args) {
	int num1 = 20;
	int num2 = 6;
	char op = '%';
	switch(op) {
	case'+':
		System.out.println("Result :" + (num1+num2));
		break;
	case'-':
		System.out.println("Result :" + (num1-num2));
		break;
	case'*':
		System.out.println("Result :" + (num1*num2));
		break;
	case'/':
		System.out.println("Result :" + (num1/num2));	
		break;
	case'%':
		System.out.println("Result :" + (num1%num2));
		break;
	default:
		System.out.println("Invalid operations");
	
	
	}
			
}
}
