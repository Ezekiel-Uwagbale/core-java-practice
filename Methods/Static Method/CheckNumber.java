public class CheckNumber{ 
	public static void main (String [] args) {
		boolean result = isEven(10);
		System.out.print(result);
	}
	
	public static boolean isEven(int number){
		if (number%2==0) {
			return true;
		}
		else {
			return false;
		}
	}
}
