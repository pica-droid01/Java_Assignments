package Assignments_GSI;

public class Assignment_3_Factorial {
public static void main(String[] args) {
	// Calculate Factorial of 7
	int i = 1;
	int fact = 1;
	
	while(i<= 7) {
		System.out.print(i);
		fact = fact * i;
		if (i <7) {
			System.out.print("*");
		}
		i++;
	}
	System.out.print("=" + fact);
}
}
