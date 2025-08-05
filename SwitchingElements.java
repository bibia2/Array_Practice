package Arrays_Practice;

public class SwitchingElements {

	public static void main(String[] args) {
		int [] arr = {9,6,7,8,5};
		//temporary array to be able to store the other variable
		int temp = arr[4];
		arr[4]=arr[0];
		arr[0]=temp;
		
		for(int value: arr) {
			System.out.print(value +" ");
		}			
	}

}
