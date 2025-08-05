package Arrays_Practice;

public class ArrayMatrix {

	public static void main(String[] args) {
//make a 10 by 10 array matrix
	int[][]array = new int[10][10];
		for (int i = 0; i<array.length; i++) {
			for (int j=i; j<i+1; j++) {
				System.out.print(i+  " " + j);
			}
		}
		
	}

}
