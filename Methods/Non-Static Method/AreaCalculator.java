public class AreaCalculator {
	public static void main(String[]args) {
	
	AreaCalculator object = new AreaCalculator();
	
	int result = object.calculateArea(10, 5);
	int answer = object.calculateArea(6);
	
	System.out.println("Area of rectangle = " + result);
	System.out.println("Area of square = " + answer);
	}
	
	public int calculateArea(int length, int width) {
		int area = length * width;
			return area;
	}
	
	public int calculateArea(int side) {
		int area = side * side;
			return area;
	}
}
