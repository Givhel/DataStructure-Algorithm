package BasicsMaths;

import java.util.*;
public class factorialofnum {
	
	static int factorial(int x) {
		int ans=1;
		for(int i=1;i<=x;i++) {
			ans=ans*i;
			
		}
		return ans;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int a=sc.nextInt();
		int ans=factorial(a);
		System.out.println("The factorial of a given number is" +" " + ans);

		
		
		
	}

}
