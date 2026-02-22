package programsNumberSeries;

public class MultiplicationTable {
	public static void main(String[] args) {
		// Outer loop for table 1 to 9
		for (int i = 1; i <= 9; i++) {
			System.out.println("Multiplication Table for " + i + ":");

			// Inner loop for multiplying by 1 to 10
			for (int j = 1; j <= 10; j++) {
				int product = i * j;
				System.out.println(i + " * " + j + " = " + product);
			}

			System.out.println(); // Blank line between tables
		}
	}

}
