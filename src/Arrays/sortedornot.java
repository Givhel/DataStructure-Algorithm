package Arrays;

public class sortedornot {

			static boolean ifarraySorted(int[]nums) {
				
				int n=nums.length;
				
				for(int i=1;i<n;i++) {
					if(nums[i]<nums[i-1]) {
						return false;
					}
				}
				
				return true;
						
				
			}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int[]arr= {1,2,3,4,5};
		if(ifarraySorted(arr)) {
			System.out.println("It's a sorted array");
		}
		else {
			System.out.println("not sorted");
		}
		

	}

}
