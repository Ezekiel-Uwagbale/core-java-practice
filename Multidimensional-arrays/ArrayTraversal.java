public class ArrayTraversal {
	public static void main(String[]args) {
	
	int total = 0;
	double average = 0;
	//int search = 50;
	
	boolean found = false;
	
	int[][] numbers = {
			{5, 10, 15},
			{20, 25, 30},
			{35, 40, 45},
	};
	
	int largest = numbers[0][0];
	int smallest = numbers[0][0];
	
	for(int row = 0; row < numbers.length; row++){
		for(int column = 0; column < numbers[row].length; column++){
		  total += numbers[row][column];
		  
		  if(numbers[row][column] > largest){
		    largest = numbers[row][column];
		  }
		  
		  if(numbers[row][column] < smallest){
		    smallest = numbers[row][column];
		  }
		  
		  if(numbers[row][column] == 50){
		    found = true;
		  }
			System.out.print(numbers[row][column]+" ");
		}
	  System.out.println();
	}
	average = (double) total / (numbers.length * numbers[0].length);
	
	if(found){
	  System.out.println("Number found");
	}
	else{
	  System.out.println("Number not found");
	}
	System.out.println("Total = " + total);
	System.out.println("Average = " + average);
	System.out.println("Largest = " + largest);
	System.out.println("Smallest = " + smallest);
	System.out.println();
	
	for(int row = 0; row < numbers.length; row++){
	  int sum = 0;
	  average = 0;
	  
	  for(int column = 0; column < numbers[row].length; column++){
	    sum += numbers[row][column];
	    average = (double) sum / numbers[row].length;
	  } 
	  System.out.println("Sum of row " + (row+1) + " = " + sum);
	  System.out.println("Average of row " + (row+1) + " = " + average);
	}
	System.out.println();
	
	for(int column = 0; column < numbers.length; column++){
	  int sum = 0;
	  average = 0;
	  
		for(int row = 0; row < numbers[column].length; row++){
		  sum += numbers[row][column];
		}
		average = (double) sum / numbers.length;
		
		System.out.println("Sum of column " + (column+1) + " = " + sum);
		System.out.println("Average of column " + (column+1) + " = " + average);
	}
	}
}
