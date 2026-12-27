public class MiniCalculator {
		public static void main(String[]args) {
			
			MiniCalculator object = new MiniCalculator();
			
			object.displayResults(20, 0);
		}
		
		
		
		public int add(int a, int b) {
			return a + b;
		}
		
		public int subtract(int a, int b) {
			return a - b;
		}
		
		public int multiply(int a, int b) {
			return a * b;
		}
		
		public boolean divisibleByB(double b) {
			return b != 0;
		}
		
		public double divide(double a, double b) {
			if (!divisibleByB(b)) {
				throw new ArithmeticException("Cannot divide by Zero(0)!");
			}
				return  a / b;
		}
		
		public void displayResults(int a, int b) {
			int result = add(a, b);
			int result2 = subtract(a, b);
			int result3 = multiply(a, b);
			
			System.out.println("Add = " + result);
			System.out.println("Subtract = " + result2);
			System.out.println("Multiply = " + result3);
			try {
				double result4 = divide(a, b);
				System.out.println("Divide = " + result4);
			}
			catch  (ArithmeticException e) {
				System.out.println(e.getMessage());
			}
		}
	}
