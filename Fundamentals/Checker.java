import java.util.Scanner;
public class Checker{
public static void main (String []args) {
Scanner checker = new Scanner (System.in);

System.out.print("Enter a number: ");
int number = checker.nextInt();

boolean isPrime=true;

if (number<2){
System.out.println(number +" is not a prime number");
}
else {
for (int counter=2;counter<number;counter++){

if (number%counter==0) {
isPrime=false;
break;
}
}
if (isPrime) {
System.out.println("Number is a prime number");
}
else {
System.out.println("Number is not a prime number");
}
}
}
