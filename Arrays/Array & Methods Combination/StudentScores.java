import java.util.Scanner;
  public class StudentScores {
	  public static void main (String[]args){
	  Scanner input = new Scanner(System.in);
	
	  System.out.print("Enter the number of scores: ");
	  int quantity = input.nextInt();
		
		int[] studentScores = collectScores(quantity, input);
		
		displayScores(studentScores);
		System.out.print("\nTotal: " + calculateTotal(studentScores));
		System.out.print("\nAverage: " + calculateAverage(studentScores));
		System.out.print("\nLargest: " + findLargest(studentScores));
		System.out.print("\nSmallest: " + findSmallest(studentScores));
		System.out.print("\nPassed: " + countPassed(studentScores));
		System.out.print("\nFailed: " + countFailed(studentScores));
	}
	
	public static void displayScores(int[] numbers) {
		
		for(int number : numbers) {
			System.out.print(number + " ");
		}
	}
	
	public static int calculateTotal(int[] numbers) {
	  int total = 0;
	  
	  for (int number : numbers){
	    total += number;
	  }
	  return total;
	}
	
	public static double calculateAverage(int[] numbers){
	  double average = (double) calculateTotal(numbers) / numbers.length;
	  return average;
	}
	
	public static int findLargest(int[] numbers){
	  int largest = numbers[0];
	  
	  for (int counter = 0; counter < numbers.length; counter++){
	    if (numbers[counter] > largest) {
	      largest = numbers[counter];
	    }
	  } 
	  return largest;
	}
	public static int findSmallest(int[] numbers){
	  int smallest = numbers[0];
	  
	  for (int counter = 0; counter < numbers.length; counter++){
	    if (numbers[counter] < smallest) {
	      smallest = numbers[counter];
	    }
	  } 
	  return smallest;
	}
	
	public static int countPassed(int[] numbers){
	  int passed = 0;
	  for (int number : numbers){
	    if (number >= 45){
	      passed++;
	    }
	  }
	  return passed;
	}
	
	public static int countFailed(int[] numbers){
	  int failed = 0;
	  for (int number : numbers){
	    if (number < 45){
	      failed++;
	    }
	  }
	  return failed;
	}
	
	public static int[] collectScores(int quantity, Scanner input){
	  
	  while (quantity < 1) {
	    System.out.print("Invalid number. Enter the number of scores: ");
	    quantity = input.nextInt();
	  }
	  
	  int[] scores = new int [quantity];
	  
	  for(int index = 0; index < scores.length; index++) {
	    System.out.print("Enter score: ");
	    scores[index] = input.nextInt();
	    
	    while (scores[index] < 0 || scores[index] > 100) {
	      System.out.print("Invalid score. Enter score between 0 to 100: ");
	      scores[index] = input.nextInt();
	    }
	  }
	  return scores;
	}
}
