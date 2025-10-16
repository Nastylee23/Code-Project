
package javaapplication5;

//Automatically imported for you
import java.util.Scanner;

public class JavaApplication5 {

    
    public static void main(String[] args) {
       // Declare variables
       String studentName;
       int testCount = 0;
       double totalScore = 0;

       // Create a Scanner object for user input
       Scanner scanner;
        scanner = new Scanner(System.in);

       // Ask for and store the student's name
       System.out.print("Please enter your name: ");
       studentName = scanner.nextLine();

       // Prompt the user for test scores
       System.out.println("Enter a test score (or 'q' to quit): ");

       while (scanner.hasNext()){
           if (scanner.hasNextDouble()) {
               double score = scanner.nextDouble();
               totalScore += score;
               testCount++;
           } else if (scanner.hasNext("q")) {
               break;
           } else {
               System.out.println("Invalid input. Please enter a number or 'q' to quit.");
               scanner.next(); // Clear invalid input
           }
           System.out.println("Enter a test score (or 'q' to quit): ");
       }

       // Close the scanner
       scanner.close();

       // Calculate and display results
       System.out.println("\nStudent: " + studentName);
       System.out.println("Test taken: " + testCount);
       
       if (testCount > 0) {
          double averageScore = totalScore / testCount;
        System.out.printf("Average score: %.2f%n", averageScore);
    } else {
        System.out.println("No test scores entered."); 
       }


    }

}
