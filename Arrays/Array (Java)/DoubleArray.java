import java.util.Arrays;
import java.util.Scanner;
	public class DoubleArray {
		public static void main (String[]args) {
			Scanner input = new Scanner(System.in);
			
			DoubleArray object = new DoubleArray ();
			
		  System.out.print("Enter the length of array you want: ");
		  int size = input.nextInt();
		  
		  int []numbers = new int [size];
		  
		  for (int counter = 0; counter < numbers.length; counter++) {
		    System.out.print("Enter a number: ");
		    int number = input.nextInt();
		    numbers[counter] = number;
		  }
		  System.out.print(Arrays.toString(object.timesTwo(numbers)));
		}
		
		public int []timesTwo(int []numbers) {
		  
		  int []doubleTheArray = new int [2 * numbers.length];
			
			for(int counter = 0; counter < doubleTheArray.length / 2; counter++) {
			  doubleTheArray[counter] = numbers[counter];
			}
			for (int counter = doubleTheArray.length / 2; counter < doubleTheArray.length; counter++){
			  int retrieve  = counter - numbers.length;
			  doubleTheArray[counter] = numbers[retrieve] * 2;
			}
			  return doubleTheArray;
		}
	}
