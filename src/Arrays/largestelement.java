package Arrays;
import java.util.*;




public class largestelement {
	
	static void inputArray(int[]arr) {
		Scanner sc=new Scanner(System.in);
		for(int i=0;i<arr.length;i++) {
			arr[i]=sc.nextInt();
		}
		sc.close();
	}
	
	static int largest(int[]arr){
		int max=arr[0];
		for(int i=0;i<arr.length;i++) {
			if(arr[i]>max) {
				max=arr[i];
			}
		}
		return max;
		
	}
	
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc=new Scanner(System.in);
		
	System.out.println("Enter the size of the array:");
	int n=sc.nextInt();
	
	int[]arr=new int[n];
	System.out.println("Enter"+ " "+ n + " elements:");
	inputArray(arr);
	
	int ans=largest(arr);
	System.out.println("Largest element:" + ans);
	sc.close();
	
	
		
		
		

	}

}
