package Arrays;
import java.util.*;
public class unionofarray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int [] arr1= {2,3,4,4,4,5};
		int [] arr2= {3,4,4,5,6};
		
		Set<Integer> set = new HashSet<>();

		// Add all from arr1
		
		for(int i=0;i<arr1.length;i++) {
			set.add(arr1[i]);
		}
		for(int i=0;i<arr2.length;i++) {
			set.add(arr2[i]);
			
		}
		
		
		
			System.out.println(set);
		
		 
		 

	}

}
