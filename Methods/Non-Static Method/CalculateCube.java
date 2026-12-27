public class CalculateCube {
	public static void main(String[]args) {
	
		CalculateCube object = new CalculateCube();
		
		int value = 3;
		int result = object.calculateCube(value);
		System.out.println("The cube of " + value + " is " + result);
	}
	
	public int calculateCube(int number) {
		int cube = number * number * number;
			return cube;
	}
}
