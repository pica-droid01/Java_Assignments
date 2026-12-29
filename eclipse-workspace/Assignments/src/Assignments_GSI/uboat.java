package Assignments_GSI;

import java.util.Scanner;

public class uboat {
public static void main(String[] args) {
	int num;
	Scanner sc = new Scanner(System.in);
	System.out.println("Please enter your number");
	num = sc.nextInt();
	if(num < 0) {
		System.out.println(num + " is negative");
	}
	else if(num==0) {
		System.out.println(num+ "is zero");
	}
	else {
		System.out.print(num + "is positive");
	}

}
}
