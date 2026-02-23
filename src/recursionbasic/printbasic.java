package recursionbasic;
// Write a code to print up to n using recursion.
import java.util.*;
public class printbasic {
	
	
public static void printNumbers(int i, int n) {
	if(i>n) return;
	System.out.println(i);
	printNumbers(i+1,n);
}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		
		printNumbers(1,n);
		

	}

}
