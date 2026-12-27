import java.util.Scanner;
public class BigAndSmallInArray {
public static void main (String [] args) {
Scanner input = new Scanner(System.in);

int [] numbers = new int [4];
System.out.print("Enter a number: ");
  numbers[0] = input.nextInt();
  
int largest=numbers[0];
int smallest=numbers[0];

for(int counter=0; counter<numbers.length; counter++) {
System.out.print("Enter a number: ");
numbers[counter] = input.nextInt();

if (numbers[counter]>largest) {
	largest=numbers[counter];
} 
if (numbers[counter]<smallest) {
	smallest=numbers[counter];
} 
}
for(int number:numbers){
System.out.print(number + " ");}
System.out.println();
System.out.println("Largest = "+largest);
System.out.println("Smallest = "+smallest);
}
}
