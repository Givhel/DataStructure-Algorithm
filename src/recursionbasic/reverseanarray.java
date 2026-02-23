package recursionbasic;

public class reverseanarray {

	// Function to print array
	
	static void printArray(int[]arr, int n) {
		System.out.println("Reversed array is ");
		
		for(int i=0;i<arr.length;i++) {
			System.out.println(arr[i]+" ");
		}
	}
	
	//Function to reverse array using recursion
	
	static void reverseArray(int[]arr, int start, int end) {
		if (start < end) {
			int temp=arr[start];
			arr[start]=arr[end];
			arr[end]=temp;
			reverseArray(arr,start+1,end-1);
		}
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n=5;
		int []arr= {5,4,3,2,1};
		reverseArray(arr,0,n-1);
		printArray(arr,n);

	}

}
