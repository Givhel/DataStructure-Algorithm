package BasicsMaths;

public class reversearray {
	
	static void printArray(int[]arr) {
		for (int i=0;i<arr.length;i++) {
			System.out.print(arr[i]+" ");
		}
	}
	
	static int[] revarray(int[]arr) {
		int i=0;
		int j=arr.length-1;
		int temp=0;;
		while(i<j) {
			temp=arr[i];
			arr[i]=arr[j];
			arr[j]=temp;
			i++;
			j--;
			
		}
		return arr;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int[]arr= {3,2,1,4,5,9,11};
		int[]ans=revarray(arr);
		System.out.println("The reverse of the given array is");
		printArray(ans);
		
		

	}

}
