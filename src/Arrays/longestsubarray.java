// works for only positie integer

package Arrays;

public class longestsubarray {
	
	static int longestsubarraysumEqual(int[]nums, int k) {
		
		int start=0, sum=0, maxLen=0;
		for(int end=0;end<nums.length;end++) {
			sum=sum+nums[end];
			
			// shrink window if sum exceeds k
			while(sum>k && start<=end) {
				sum=sum- nums[start];
				start++;
			}
			//check i current windows sums to k
			if(sum==k) {
				maxLen=Math.max(maxLen, end-start+1);
			}
			
		}
		return maxLen;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int[] arr= {10,5,2,7,1,9};
		int k=15;
		
		int ans=longestsubarraysumEqual(arr,k);
		System.out.println(ans);
		
		
		

	}

}
