import java.util.Scanner;
	public class StudentGradeAnalyzer {
		public static void main(String[]args) {
			Scanner input = new Scanner(System.in);
		
			StudentGradeAnalyzer object = new StudentGradeAnalyzer();
		
			System.out.print("Enter your name: ");
			String name = input.nextLine();
		
			System.out.print("Enter your score: ");
			int score = input.nextInt();
		
			object.displayResults(name, score);
		}
	
		public String getGrade(int score) {
			if (!isValidScore (score)){
				return "Invalid Score!!!";
			}
			else if (score >= 70 && score <=100) {
		 		return "A";
			}
			else if (score >= 60 && score <= 69 ) {
		 		return "B";
			}
			else if (score >= 50 && score <= 59 ) {
		 		return "C";
			}
			else if (score >= 45 && score <= 49 ) {
		 		return "D";
			}
			else {
		 		return "F";
			}
		}
		
		public boolean isValidScore (int score) {
		  return score >= 0 && score <= 100;
		}
	
		public boolean isPassed(int score) {
			return isValidScore (score) && score >= 45;
		}
	
			public void displayResults(String name, int score) {
				if (isValidScore ( score)) {
				String result = getGrade(score);
				boolean answer = isPassed(score);
			
				System.out.println("Student Name: " + name);
				System.out.println("Score: " + score);
				System.out.println("Grade: " + result);
				System.out.println("Passed: " + answer);
				}
				else {
				System.out.println("Invalid score entered");
				}
			}
}
