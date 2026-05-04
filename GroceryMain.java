import java.util.*;
import java.io.*;

public class GroceryMain {

	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner input = new Scanner(System.in);
		
		
		String[] names = new String[50]; 
		double[] prices = new double[50]; 
		int count = 0;
		 
		 count = loadGroceryData("groceries.txt", names, prices);
		
		 double average = calculateAveragePrice(prices, count);
		 
		 writeReport(names, prices, count, average);
		 
		 System.out.println("Report generated: grocery_report.txt");
    }
		 public static int loadGroceryData(String filename, String[] names, double[] prices) {
			 int count = 0;

		        try {
		            File file = new File(filename);
		            Scanner input = new Scanner(file);

		            while (input.hasNextLine() && count < 50) {
		                String line = input.nextLine();

		                
		                String[] parts = line.split(",");

		                if (parts.length == 2) {
		                    names[count] = parts[0].trim();
		                    prices[count] = Double.parseDouble(parts[1].trim());
		                    count++;
		                }
		            }
		   
			} catch (FileNotFoundException e) {
	            System.out.println("Error: File not found.");
	        } catch (NumberFormatException e) {
	            System.out.println("Error: Invalid number format.");
	        }

	        return count;
	    }

	    // 2. Calculate average price
	    public static double calculateAveragePrice(double[] prices, int count) {
	        if (count == 0) return 0.0;

	        double sum = 0;

	        for (int i = 0; i < count; i++) {
	            sum += prices[i];
	        }

	        return sum / count;
	    }

	    // 3. Write report to file
	    public static void writeReport(String[] names, double[] prices, int count, double average) {
	        try {
	            PrintWriter writer = new PrintWriter("grocery_report.txt");

	            writer.println("GROCERY ITEMS REPORT");
	            writer.println("-------------------------");

	            for (int i = 0; i < count; i++) {
	                writer.printf("%-15s $%.2f%n", names[i], prices[i]);
	            }

	            writer.println("-------------------------");
	            writer.printf("Average Price: $%.2f%n", average);

	            writer.close();

	        } catch (FileNotFoundException e) {
	            System.out.println("Error: Could not create output file.");
	        }
	        }
	    }
	   
        


	


