package Arrays;

public class maxconsecutives1 {
	
	static int findMaxConsecuivesone(int[]nums) {
		  int count = 0;
	        int maxCount = 0;

	        for (int i = 0; i < nums.length; i++) {
	            if (nums[i] == 1) {
	                count++; // Increase count of 1s
	                if (count > maxCount) {
	                    maxCount = count; // Update max
	                }
	            } else {
	                count = 0; // Reset count if 0 is found
	            }
	        }

	        return maxCount;
	    }
	
	
	public static void main(String[] args) {
		
		int[]arr= {1,1,0,0,1,1,1,0,1,1,1,1};
		int ans=findMaxConsecuivesone(arr);
		System.out.println(ans);
		
		
	}

}
