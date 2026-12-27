public class Sort {
	public static void main(String[]args) {
	
	int[] numbers = {65, 12, 89, 60, 55};

for (int counter = 0; counter < numbers.length-1; counter++) {
	for (int inner = 0; inner < numbers.length-1-counter; inner++) {
	
		if (numbers[inner]>numbers[inner+1]) {
			int temp = numbers[inner];
			numbers[inner] = numbers[numbers.length - 1 - counter];
			numbers[numbers.length - 1 - counter] = temp;
		}
	}
}
		
for (int number : numbers) {
	System.out.print(number + " ");
}
}
}
