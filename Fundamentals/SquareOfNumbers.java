import java.util.Scanner;
public class SquareOfNumbers {
public static void main (String[] args) {
Scanner input = new Scanner(System.in);

System.out.print("Enter first number: ");
int number = input.nextInt();

int numberSquare = number*number;


if (numberSquare==100) {
System.out.println("Number is equal to 100");
}
if (numberSquare!=100) {
System.out.println("Number is not equal to 100");
}
if (numberSquare>100) {
System.out.println("Number is greater than to 100");
}
if (numberSquare<100) {
System.out.println("Number is less than to 100");
}

}
}
