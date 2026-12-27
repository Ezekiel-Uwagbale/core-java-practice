import java.util.Scanner;
	public class RepeatedAverage {
		public static void main (String [] args) {
		Scanner input = new Scanner(System.in);
    
    System.out.print("Guess a number from (1-100): ");
    int number = input.nextInt();;
    int average = 0;

    while(number != -1) {
    average = number;
    number = Number(prompt("Enter your average: "));
    }
    System.out.println(average);
    }
    }
