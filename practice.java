package Arrays_Practice;
import java.util.Scanner;
public class practice{

	public static void main(String[] args) {
		int[] a = new int[4];
      Scanner sc = new Scanner(System.in);
      for(int i=0; i<4; i++)
      {
          System.out.print("Please give integer positive number: ");
          a[i] = sc.nextInt();
      }

      System.out.print("\nUnsorted: ");
      for(int i=0; i<4; i++)
          System.out.print(a[i] + " ");
      System.out.println();

      for(int i=0; i<a.length-1; i++){
          for(int j=0; j<a.length-1-i; j++){
              if(a[j] > a[j+1]){
                  int temp = a[j];
                  a[j] = a[j+1];
                  a[j+1] = temp;
              }
          }
          System.out.print("\nIteration " + i + " Output is ");
          for(int x=0; x<4; x++)
              System.out.print(a[x] + " ");
      }

      System.out.print("\n\nSorted: ");
      for(int i=0; i<4; i++)
          System.out.print(a[i] + " ");

	}

}
