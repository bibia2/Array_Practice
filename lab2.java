package Arrays_Practice;
import java.util.Scanner;
public class lab2{
	
	public static void modify(int[]array) {
		System.out.print("\nThe updated array is: ");
		for (int i = 0; i < array.length; i++) {
            array[i] += 1;
    	} 
	 }
	
	public static void main(String[] args) {
	Scanner scan = new Scanner(System.in);
	int[]a= new int[4];
	for(int i=0; i<4; i++)
    {
        System.out.print("Please enter an integer: ");
        a[i] = scan.nextInt();
    }

    System.out.print("\nThe original array is: ");
    for(int i=0; i<4; i++)
        System.out.print(a[i] + " ");
    System.out.println();
    
    modify(a);
    for(int i=0; i<4; i++) {
    	System.out.print(a[i] + " ");
    }
    
    
    }	 
}
	        


