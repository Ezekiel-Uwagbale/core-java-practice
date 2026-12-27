public class FacedTriangle {
public static void main(String [] args) { 
PrintTriangle();
}
public static void PrintTriangle() {
int middle=(13/2)+1;
for(int level=middle; level>=1; level--) {
for(int space=level; space<=1+middle-2; space++) {
System.out.print(" ");
}
for (int rows=level; rows>=1; rows--) {
System.out.print(rows);
}
for(int row2=2; row2<=level; row2++) {
System.out.print(row2);
}
System.out.println();
}
}
}

