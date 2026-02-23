package leetcode;

import java.util.Map;
import java.util.HashMap;

public class TwoSum {
	
	
	public int[] twoSum(int[]nums, int target) {
		// Create a HashMap to store numbers and their indices
		Map<Integer, Integer> map = new HashMap<>();
		
		for(int i=0;i<nums.length;i++) {
			//calculate the complement of the current number
			int complement = target - nums[i];
			
			//check if the complement is already in the map
			if(map.containsKey(complement)) {
				//if found, return the indices of the complement and the current number
				return new int[] {map.get(complement), i};
			}
			//otherwise, add the current number and its index to the map
			map.put(nums[i], i);
		}
		//Return an empty array if no solution is found(this case won't occur as per problem contraints)
		return new int[] {};
		
	}
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int[]nums= {3,4,6,8};
		int target=10;
		TwoSum obj = new TwoSum();
		int[] ans = obj.twoSum(nums, target);
		System.out.println(ans[0]+" "+ans[1]);
		
		
		
		
	}

}
