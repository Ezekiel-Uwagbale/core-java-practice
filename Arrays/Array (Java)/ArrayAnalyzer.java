public class ArrayAnalyzer {
	public static void main(String[]args) {
	
	int[] integer = {12, 7, 20, 15, 8, 25, 30};
	
	int sum = 0;
	int largest = integer[0];
	int smallest = integer[0];
	int evenCounter = 0;
	int oddCounter = 0;
	
	for (int counter = 0; counter < integer.length; counter++) {
	  if (counter==0) {
		  System.out.print(integer[counter]);
		}
		else {
		  System.out.print(", " + integer[counter]);
		}
		
		sum = sum + integer[counter];
		
		if(integer[counter] > largest) {
			largest = integer[counter];
		}
		if(integer[counter] < smallest) {
			smallest = integer[counter];
		}
		
		
		if (integer[counter] % 2 == 0) {
				evenCounter++;
		}
		else {
				oddCounter++;
		}
	}
	
	
		System.out.println("\nSum = " + sum);
		
		double average = (double) sum / integer.length;
		System.out.println("Average = " + average);
		
		System.out.println("Smallest = " + smallest);
		System.out.println("Largest = " + largest);
		
		System.out.println("Total number of even integers in array is " + evenCounter);
		System.out.println("Total number of odd integers in array is " + oddCounter);
	}
}
