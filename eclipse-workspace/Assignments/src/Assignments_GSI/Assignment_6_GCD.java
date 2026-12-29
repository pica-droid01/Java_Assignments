package Assignments_GSI;

public class Assignment_6_GCD {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
//    int num1 = 24;
//    int num2 = 36;
//    int i = num1;
////    GCD= 12; 
//    while(i >= 1) {
//    	if(num1 % i ==0 && num2 % i ==0) {
//    		System.out.println("GCD is "+ i);
//    		break;
//    	}
//    	i--;
//    }
		//assuming that first number is smaller
		int num1 =24;
		int num2 = 36;
		int gcd = 1;
		int count =1;
		while (count <= num1) {
			if(num1%count==0 && num2%count==0) 
				gcd = count;
				count++;
			
		}
			System.out.println("GCD is " + gcd);
				
		
	}

}
