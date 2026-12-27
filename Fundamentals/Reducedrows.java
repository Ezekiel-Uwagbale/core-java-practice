public class Reducedrows {
public static void main(String [] args) { 

for (int counter=1; counter<=8; counter++) {
for (int column=counter; column<=8; column++) {
System.out.print(column);
}
System.out.println();
}
for (int level=8; level>=1; level--) {
for (int row=level; row<=8; row++) {
System.out.print(row);
}
System.out.println();
}
}
}
