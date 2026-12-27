import java.util.Scanner;
public class ArrayOfNumbers {
public static void main (String [] args) {
Scanner input = new Scanner(System.in);

int [] numbers = new int [5];
int sum =0;

for(int counter=0; counter<numbers.length; counter++) {
System.out.print("Enter a number: ");
int number = input.nextInt();
numbers[counter] = number;
sum+=numbers[counter];
}

for(int number:numbers){
System.out.print(number + " ");}
System.out.println();
System.out.println("Sum = "+sum);
}
}
