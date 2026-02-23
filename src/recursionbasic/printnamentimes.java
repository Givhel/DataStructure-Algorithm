package recursionbasic;

public class printnamentimes {

	
	static void printname(int i, int n) {
		
		// Base condition
		
		if(i>n) return;
		System.out.println("Kunal");
		
		// Function call tp print till i increments
		
		printname(i+1,n);
		
		
		
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int n=7;
		printname(1,n);

	}

}
