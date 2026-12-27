public class NumberAnalyzer {
	public static void main(String[]args) {
	
		NumberAnalyzer object = new NumberAnalyzer();
		
		object.displayResults(8);
	}
		
	public boolean isEven(int number) {
		return number%2==0;
	}
	
	public int calculateSquare(int number) {
		return number * number;
	}
	
	public void displayResults(int number) {
		boolean result = isEven(number);
		int answer = calculateSquare(number);
		
		System.out.println("Is " + number + " even? " + result);
		System.out.println("Square of " + number + " = " + answer);
	}
}
