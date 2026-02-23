package sorting;


public class selection_sort {

	static void selectionsort(int[]arr, int n) {
		for(int i=0;i<n-1;i++) {
			int mini = i;
			for(int j=i+1; j<n;j++) {
				if(arr[j]<arr[mini]) {
					mini=j;
				}
			}
			//swap
			int temp=arr[mini];
			arr[mini]=arr[i];
			arr[i]=temp;
			
		}
		System.out.println("After selection sort");
		for(int i=0;i<n;i++) {
			System.out.println(arr[i]+" ");
		}
		System.out.println();
		
	}
	
	public static void main(String[] args) {
		
		int[]arr= {34,41,32,23};
		int n=4;
		selectionsort(arr,4);
		
		
	}
}
