package recursionbasic;

import java.util.Scanner;

public class factorialofanumber {

	static int fact (int X) {
		if (X==0) {
			return 1;
		}
		return X * fact(X-1);
		
		
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc=new Scanner(System.in);
		int a=sc.nextInt();
		int ans=fact(a);
		System.out.println("The factorial of a given number is "+" "+ans);

	}

}
