public class OverloadMultiplication {
	public static void main(String[]args) {
		multiply(5, 4);
		multiply(5, 4, 2);
	}
	
	public static void multiply(int first, int second) {
		int multiply = first * second;
		System.out.println("The product of " + first + "and" + second + " is " + multiply);
	}
	
	public static void multiply(int first, int second, int third) {
		int multiply = first * second * third;
		System.out.println("The product of " + first + ", " + second + " and " + third + " is " + multiply);
	}
}
