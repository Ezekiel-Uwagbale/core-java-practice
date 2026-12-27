public class SquareOfNumbers{ 
	public static void main (String [] args) {
		int result = calculateSquare(5);
		System.out.println(result);
	}

	public static int calculateSquare(int number) {
		int square = number*number;
		return square;
		}
	}
