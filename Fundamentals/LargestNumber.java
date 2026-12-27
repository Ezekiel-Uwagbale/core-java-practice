import java.util.Scanner;
public class LargestNumber{
public static void main (String [] args) {
Scanner input = new Scanner(System.in);

  int [] number = new int [6];
  
  for (int count= 0; count<number.length; count++) {
    System.out.print("Enter a number: ");
    number [count] = input.nextInt(); 
  }
 int result = largest(number);
 System.out.println("Largest = " + result);
  }
  public static int largest (int [] number) {
    int largest = number [0];
    for (int count= 1; count<number.length; count++) {
      if (number [count]>largest){
        largest = number [count];
      } 
    }
    return largest;
  }
  }
