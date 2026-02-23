package recursionbasic;

public class sumonnnumbers {
	
	static int sumnumber (int n) {
		
		// base condition
		
		if (n==0) {
			return 0;
		}
		return n + sumnumber(n-1);
		
		
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n=5;
		System.out.println(sumnumber(n));
		

	}

}
