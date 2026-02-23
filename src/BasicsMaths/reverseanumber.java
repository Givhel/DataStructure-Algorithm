//(Can't reverse 2100, it'll give 21, but not 0021).

package BasicsMaths;
import java.util.*;
public class reverseanumber {
	
	static int reversenumber (int num){
		int rev=0;
		while(num!=0) {
			int digit=num%10;
			
			// TO check the overflow
			// if(rev > Integer.MAX_VALUE/10 || (rev == Integer.MAX_VALUE/10 && digit>7)) 
			// if(rev<Integer.MIN_VALUE/10 || (rev == Integer.MIN_VALUE/10 && digit<-8))
			rev=digit+rev*10;
			num/=10;
		}
		return rev;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
       Scanner sc=new Scanner(System.in);
       System.out.println("Enter a number");
       int x=sc.nextInt();
       int ans=reversenumber(x);
       System.out.println("The reverse of a given number i.e"+" "+x+" "+"is"+" "+ans);
       
	}

}
