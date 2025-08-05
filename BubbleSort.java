package Arrays_Practice;

public class BubbleSort {

	public static void main(String[] args) {
		int []arr = {3,4,8,7,2};
		for (int i = 0; i<arr.length -1; i++) {
			for (int j =0; j<arr.length-i-1;j++) {
				int temp = arr[j];
					arr[j]= arr[j+1];
						arr[j+1]=temp;
			}
		}
	System.out.println("\n\nSorted array: ");
		for(int value : arr) {	
			System.out.print(value + " ");
	}
	
	
		
	}
}
