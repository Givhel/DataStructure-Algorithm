package Arrays;

public class findamissingnum {

	static int missingnum(int[]arr) {
		
		int n=arr.length;
		int actualSum=n*(n+1)/2;
		int expectedSum=0;
		
		for(int i=0;i<arr.length;i++) {
			expectedSum+=arr[i];
		}
		return actualSum-expectedSum;
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		int[]arr= {0,1,2,3,4,9,7,6,8};
		int ans=missingnum(arr);
		System.out.println(ans);
		
	}

}
