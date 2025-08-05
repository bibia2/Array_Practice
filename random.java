package Arrays_Practice;
import java.util.*;
public class random {

	public static void main(String[] args) {
		Random rand = new Random(); 
        int[] numbers = new int[10]; 

        for (int i = 0; i < numbers.length; i++) {
            numbers[i] = rand.nextInt(200) + 10;
        }

        // Print the array
        System.out.println("Random numbers: " + Arrays.toString(numbers));
	}

}
