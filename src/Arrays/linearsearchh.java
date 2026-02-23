package Arrays;

public class linearsearchh {
	
	static int linearSearch(int[]nums, int k ) {
		for(int i= 0; i<nums.length;i++) {
			if(nums[i]==k) {
				return i;
			}
		}
		return -1;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[]arr= {2,3,41,1,4};
		int k=9;
		int ans=linearSearch(arr,k);
		System.out.println(ans);

	}

}
