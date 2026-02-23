package BasicsMaths;
import java.util.*;


public class CountDigits {

	static int Digitscount (int num) {
		int count=0;
		while(num!=0) {
			int digit=num%10;
			count++;
			num=num/10;
		}
		return count;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
			Scanner sc=new Scanner(System.in);
			
		System.out.println("Enter any digit");
		
			int x=sc.nextInt();
			int ans= Digitscount(x);
			System.out.println("The number of digit is"+" "+ ans);

	}

}
