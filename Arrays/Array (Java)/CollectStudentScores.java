import java.util.Scanner;
	public class CollectStudentScores{
		public static void main(String[]args) {
			Scanner input = new Scanner(System.in);
			
			System.out.print("Enter the number of scores you want: ");
			int quantity = input.nextInt();
			
			while (quantity < 1) {
			  System.out.print("Invalid number of scores. Enter a valid number: ");
			  quantity = input.nextInt();
			}
			  
			  int[] studentScores = new int [quantity];
			
			  for (int index = 0; index < studentScores.length; index++) {
			
				  System.out.print("Enter score: ");
				  studentScores[index] = input.nextInt();
				
				  while (studentScores[index] < 0 || studentScores[index] > 100){
				    System.out.print("Invalid score. Enter a score between 0 and 100: ");
				    studentScores[index] = input.nextInt();
				  }
				
			  }
			
			  for (int score : studentScores) {
				  System.out.print(score + " ");
			  }
		}
	}
