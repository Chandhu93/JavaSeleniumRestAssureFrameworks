package programsNumberSeries;

public class MultiplicationTableSideBySide {
	public static void main(String[] args) {
		// We want 1 to 9 tables
		int maxTable = 9;
		int maxMultiplier = 10;
		
		for (int j = 1; j <= maxMultiplier; j++) {
			String row = ""; // build the row as a string
			for (int i = 1; i <= maxTable; i++) {
				int product = i * j;
				// create a string like "1*1=1   "
				String cell = i + "*" + j + "=" + product;

				// pad with spaces so all cells have roughly same width (8 chars)
				while (cell.length() < 8) {
					cell += " ";
				}
				row += cell;
			}
			System.out.println(row); // print the whole row
		}
		

//		// Outer loop for multiplier (1 to 10)
//		for (int j = 1; j <= maxMultiplier; j++) {
//			// Inner loop for table number (1 to 9)
//			for (int i = 1; i <= maxTable; i++) {
//				System.out.printf("%d*%d=%-4d\t", i, j, i * j);
//			}
//			System.out.println(); // New line after each multiplier row
//		}

		
		
	} 
}
