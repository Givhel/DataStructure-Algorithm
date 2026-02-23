package BasicsMaths;

import java.util.Scanner;

public class armstrongnumber {
	
	public static boolean isArmstrong (int num) {
		
		int original=num;
		int digits=String.valueOf(num).length();
		int sum=0;
		
		while(num>0) {
			int digit=num%10;
			sum+=(int)Math.pow(digit, digits);
			num/=10;
		}
		
		return sum==original;
	}
	
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a number");
		
		int n=sc.nextInt();
		
		if(isArmstrong(n)) {
			System.out.println("It's a palindrome"+" "+ n);
		}
		else {
			System.out.println("It's not a palindrome"+" "+n);
		}
		
		

	}

}
