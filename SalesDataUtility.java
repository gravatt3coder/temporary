/*
 * Class: CMSC203
 * Instructor: Ashique Tanveer
 * Description: Utility class to compute totals, averages, and highest/lowest values
 * for a 2D ragged array of sales data.
 * Due: April 24, 2026
 * Platform/compiler: IntelliJ IDEA / Java
 * I pledge that I have completed the programming assignment independently.
 * I have not copied the code from a student or any source.
 * I have not given my code to any student.
 * Print your Name here: ROBERT H. GRAVATT
 */

public class SalesDataUtility {

    // 1. Get total of all elements in the ragged array
    public static double getTotal(double[][] data) {
        double overallTotal = 0.0;
        for (double[] storeRow : data) {
            for (double salesAmount : storeRow) {
                overallTotal += salesAmount;
            }
        }
        return overallTotal;
    }

    // 2. Get average of all elements in the ragged array
    public static double getAverage(double[][] data) {
        double overallTotal = 0.0;
        int numberOfEntries = 0;

        for (double[] storeRow : data) {
            for (double salesAmount : storeRow) {
                overallTotal += salesAmount;
                numberOfEntries++;
            }
        }
        if (numberOfEntries == 0) {
            return 0.0;
        }
        return overallTotal / numberOfEntries;
    }

    // 3. Get total of a row
    public static double getRowTotal(double[][] data, int row) {
        double rowTotal = 0.0;
        for (double salesAmount : data[row]) {
            rowTotal += salesAmount;
        }
        return rowTotal;
    }

    // 4. Get total of a column (skipping rows that don't have this column)
    public static double getColumnTotal(double[][] data, int col) {
        double columnTotal = 0.0;
        for (double[] storeRow : data) {
            if (col < storeRow.length) {
                columnTotal += storeRow[col];
            }
        }
        return columnTotal;
    }

    // 5. Get highest in a row
    public static double getHighestInRow(double[][] data, int row) {
        double highestValue = data[row][0];
        for (double salesAmount : data[row]) {
            if (salesAmount > highestValue) {
                highestValue = salesAmount;
            }
        }
        return highestValue;
    }

    // 6. Get lowest in a row
    public static double getLowestInRow(double[][] data, int row) {
        double lowestValue = data[row][0];
        for (double salesAmount : data[row]) {
            if (salesAmount < lowestValue) {
                lowestValue = salesAmount;
            }
        }
        return lowestValue;
    }

    // 7. Get highest in entire array
    public static double getHighestInArray(double[][] data) {
        double highestValue = Double.NEGATIVE_INFINITY;
        for (double[] storeRow : data) {
            for (double salesAmount : storeRow) {
                if (salesAmount > highestValue) {
                    highestValue = salesAmount;
                }
            }
        }
        return highestValue;
    }

    // 8. Get lowest in entire array
    public static double getLowestInArray(double[][] data) {
        double lowestValue = Double.POSITIVE_INFINITY;
        for (double[] storeRow : data) {
            for (double salesAmount : storeRow) {
                if (salesAmount < lowestValue) {
                    lowestValue = salesAmount;
                }
            }
        }
        return lowestValue;
    }
}