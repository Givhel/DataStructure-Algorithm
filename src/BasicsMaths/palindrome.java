package BasicsMaths;

import java.util.Scanner;

public class palindrome {
	
	static boolean isPalindrome (int x) {
	// Negative numbers and numbers ending with 0
		if(x<0 || (x%10==0 && x!=0)) {
			return false;
		}
	// checking reversedHalf
		int reversedHalf = 0;
		while(x>reversedHalf) {
			int digit = x%10;
			reversedHalf = reversedHalf*10 + digit;
			x/=10;
		}
		
		// check for both even and odd no. of digits
		
		return x==reversedHalf || x==reversedHalf/10;
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner sc=new Scanner(System.in);
	       System.out.println("Enter a number");
	       int x=sc.nextInt();
	       
	       if (isPalindrome(x)) {
	    	   System.out.println(x+" is a palindrome. ");
	    	   
	       }
	       else {
	    	   System.out.println(x+" is not a palindrome.");
	    	   
	       }
	       
	       sc.close();
	       
	       
	}

}
