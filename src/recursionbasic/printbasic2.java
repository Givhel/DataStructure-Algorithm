package recursionbasic;

// write a program to print from n to 1
public class printbasic2 {
	
	public static void printNumbers(int i, int n) {
		if(i>n) return;
		System.out.println(n);
		printNumbers(i,n-1);
	}
	public static void main(String[] args) {
		
		int n=9;
		printNumbers(1,n);
		
		
	}

}
