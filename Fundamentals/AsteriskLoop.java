import java.util.Scanner;
public class AsteriskLoop {
public static void main (String []args) {
Scanner checker = new Scanner (System.in);

System.out.print("Enter the number of rows you want: ");
int rows = checker.nextInt();
int middle = (rows / 2) + 1;
int median = rows/2;

for (int level=1; level<=middle; level++) {
if (rows%2==0) {
break;
}
for (int space=level; space<=1+middle-2; space++) {
System.out.print(" ");
}
for(int star=1; star<=2*level-1; star++) {
System.out.print("*");
}
System.out.println();
}
for (int step=median; step>=1; step--) {
if (rows%2==0) {
break;
}
for (int spacebar=step; spacebar<=1+middle-2; spacebar++) {
System.out.print(" ");
}
for(int asterisk=1; asterisk<=2*step-1; asterisk++) {
System.out.print("*");
}
System.out.println();
}
}
}
