/*
This program will read a text file of numbers produced by the user and analyse its content.
The program will find the largest and smallest numbers and average of all numbers.

INPUT File:
The program expects the INPUT file to be at the
FinalProject folder, which is part of this project file.
The user will provide the file name.
A TEST FILE WITH THE NAME "test.txt" is provided in the Working Directory for testing.

OUTPUT
In addition to the results displayed on the screen, the program would also create
an output file with all statistics in display for documentation.
The output file name is the same as the input file name with a prefix of "out" in the front.

The program expects one number per line.
Numbers can be integers, decimal, negative and positive.
In case of invalid input in the text file such as a non-numeric field,
the program will display a message, and discard the line
but would continue processing for all remaining valid records.

last edited July 2, 2023 by M.Nguyen
 */

// IMPORT ALL JAVA IO/UTIL package(s)
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class FileNumSearch {

    public static void main(String[] args) {
        //Initiate variables and reader/writer
        BufferedReader reader;
        BufferedWriter writer;
        double minNum = 0;
        double maxNum = 0;
        double totalNum = 0;
        int count = 0;
        int maxRecLocation = 0;
        int minRecLocation = 0;

        // Get the file name from the user
        Scanner scanner = new Scanner(System.in);
        System.out.print("\nInsert your file in the FinalProject folder and Enter its  file name: ");
        String fileName = scanner.nextLine();
        String outName = "out" + fileName; // Set output file name in relation to input name

        // First Try/Catch to open input and output file and make sure there is no exception
        try {
            reader = new BufferedReader(new FileReader(fileName));
            writer = new BufferedWriter(new FileWriter(outName ));
        } catch (FileNotFoundException e) {
            String eMessage = "The specified file was not found: " + e.getMessage();
            System.out.println(eMessage);
            return; // Exit the program since the file is not found
        } catch (IOException e) {
            String eMessage = "Error occurred while creating the file: " + e.getMessage();
            System.out.println(eMessage);
            return; // Exit the program due to an error
        }

        // Second Try/Catch for main processing of reading and writing files
        try {
            String line;
            int numRecords = 0;
            while ((line = reader.readLine()) != null) {
                //Nested Try/Catch to make sure that numbers are in the input file
                try {
                    numRecords++;
                    double number = Double.parseDouble(line);
                    count++;
                    // Initiate minimum and maximum values and location from first record
                    if (count == 1) {
                        maxNum = number;
                        minNum = number;
                        maxRecLocation = 1;
                        minRecLocation = 1;
                    }

                    // Find minimum number
                    if (number < minNum) {
                        minNum = number;
                        minRecLocation = numRecords;
                    }
                    // Find maximum number
                    if (number > maxNum) {
                        maxNum = number;
                        maxRecLocation = numRecords;
                    }
                    // Calculate sum of numbers
                    totalNum += number;
                } catch (NumberFormatException e) {
                    System.out.println("\nInvalid number format encountered. Skipping line: " + line + " at record number " + numRecords);
                }
            }

            if (count > 0) {
                double average = totalNum / count; // Calculate average of all numbers

                // Write the results to the output file
                writer.write("PROCESSING RESULTS FOR " + fileName +"\n");
                writer.write("Number or records read: " + numRecords + "\n");
                writer.write("The number of valid records is: " + count + "\n");
                writer.write("The following result is based on VALID RECORDS ONLY: \n");
                writer.write("The smallest number is: " + minNum + " at record number " + minRecLocation + "\n");
                writer.write("The biggest number is : " + maxNum + " at record number " + maxRecLocation + "\n");
                writer.write("Sum of all numbers is: " + String.format("%.2f", totalNum) + "\n");
                writer.write("Average of numbers is : " + String.format("%.2f", average) + "\n");

                // Write the results to Console
                System.out.println("\nPROCESSING RESULTS FOR " + fileName +"\n");
                System.out.println("Number or records read: " + numRecords + "\n");
                System.out.println("The number of valid records is: " + count + "\n");
                System.out.println("The following result is based on VALID RECORDS ONLY: \n");
                System.out.println("The smallest number is: " + minNum + " at record number " + minRecLocation + "\n");
                System.out.println("The biggest number is : " + maxNum + " at record number " + maxRecLocation + "\n");
                System.out.println("Sum of all numbers is: " + String.format("%.2f", totalNum) + "\n");
                System.out.println("Average of numbers is : " + String.format("%.2f", average) + "\n");

                System.out.println("\nResults written and saved also in FinalProject folder under file name: " + outName);
            } else {
                System.out.println("The input file is empty.");
            }
        } catch (IOException e) {
            String eMessage = "Error occurred while reading/writing the file: " + e.getMessage();
            System.out.println(eMessage);
        } finally {
            try {
                reader.close(); // Close reader
                writer.close(); // Close writer
            } catch (IOException e) {
                System.out.println("Error occurred while closing the file: " + e.getMessage());
            }
        }
    } // end main
}  //end class
