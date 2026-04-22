/*
 * Class: CMSC203
 * Instructor: Ashique Tanveer
 * Description: Handles file input and output operations for reading ragged array
 * sales data and writing summary reports.
 * Due: April 24, 2026
 * Platform/compiler: IntelliJ IDEA / Java
 * I pledge that I have completed the programming assignment independently.
 * I have not copied the code from a student or any source.
 * I have not given my code to any student.
 * Print your Name here: ROBERT H. GRAVATT
 */

import java.io.*;
import java.util.*;

public class SalesFileIO {

    // Read file into ragged array
    public static double[][] readSalesData(String filename) throws FileNotFoundException {
        File inputFile = new File(filename);
        Scanner fileScanner = new Scanner(inputFile);
        List<double[]> salesDataRows = new ArrayList<>();

        while (fileScanner.hasNextLine()) {
            String lineOfData = fileScanner.nextLine().trim();
            if (!lineOfData.isEmpty()) {
                String[] stringValues = lineOfData.split("\\s+");
                double[] numericRow = new double[stringValues.length];
                for (int columnIndex = 0; columnIndex < stringValues.length; columnIndex++) {
                    numericRow[columnIndex] = Double.parseDouble(stringValues[columnIndex]);
                }
                salesDataRows.add(numericRow);
            }
        }
        fileScanner.close();

        return salesDataRows.toArray(new double[salesDataRows.size()][]);
    }

    // Write formatted summary to output file
    public static void writeSummary(String filename, double[][] data) throws IOException {
        PrintWriter pw = new PrintWriter(new FileWriter(filename));

        pw.printf("Total sales: %.2f\n", SalesDataUtility.getTotal(data));
        pw.printf("Average sale: %.2f\n", SalesDataUtility.getAverage(data));

        for (int i = 0; i < data.length; i++) {
            pw.printf("Row %d total: %.2f\n", i, SalesDataUtility.getRowTotal(data, i));
        }

        // Determine maximum number of columns to print column totals
        int maxCols = 0;
        for (double[] row : data) {
            if (row.length > maxCols) {
                maxCols = row.length;
            }
        }

        for (int i = 0; i < maxCols; i++) {
            pw.printf("Column %d total: %.2f\n", i, SalesDataUtility.getColumnTotal(data, i));
        }

        pw.close();
    }
}