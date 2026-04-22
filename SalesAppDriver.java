/*
 * Class: CMSC203
 * Instructor: Ashique Tanveer
 * Description: Console driver that prompts the user for file names and processes
 * the ragged array sales data.
 * Due: April 24, 2026
 * Platform/compiler: IntelliJ IDEA / Java
 * I pledge that I have completed the programming assignment independently.
 * I have not copied the code from a student or any source.
 * I have not given my code to any student.
 * Print your Name here: ROBERT H. GRAVATT
 */

import java.util.Scanner;
import java.io.IOException;

public class SalesAppDriver {

    public static void main(String[] args) {
        Scanner keyboard = new Scanner(System.in);

        System.out.println("Store Sales Data Processor");
        System.out.println("--------------------------");

        System.out.print("Enter the input file name (e.g., salesdata.txt): ");
        String inputFile = keyboard.nextLine().trim();

        System.out.print("Enter the output file name (e.g., sales_summary.txt): ");
        String outputFile = keyboard.nextLine().trim();

        try {
            double[][] data = SalesFileIO.readSalesData(inputFile);
            System.out.println("\nData successfully loaded from " + inputFile);

            SalesFileIO.writeSummary(outputFile, data);
            System.out.println("Summary report successfully generated and saved to " + outputFile);

        } catch (IOException e) {
            System.out.println("Error processing files: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("Error: The input file contains non-numeric data.");
        }

        keyboard.close();
    }
}
