
package javaapplication8.questionone;

import java.util.Scanner;

public class JavaApplication8QuestionOne {
    static double mark1; 
    static double mark2;
    static double mark3;
    static double mark4;
    static double mark5;
    static double mark6;
    static double mark7;
    static double mark8;
    static double mark9;
    static double mark10;
    
    static double totalMarks;
    static double average;
            

    
    public static void main(String[] args) {
      Scanner s = new Scanner(System.in);
      System.out.println("Enter your last 10 exam marks :");
      mark1=s.nextDouble();
      mark2=s.nextDouble();
      mark3=s.nextDouble();
      mark4=s.nextDouble();
      mark5=s.nextDouble();
      mark6=s.nextDouble();
      mark7=s.nextDouble();
      mark8=s.nextDouble();
      mark9=s.nextDouble();
      mark10=s.nextDouble();
      //total marks
      totalMarks=mark1 + mark2 + mark3 + mark4 + mark5 + mark6 + mark7 + 
              mark8 + mark9 + mark10;
      
      //average mark
      average = totalMarks/10;
      
      System.out.println("Your average is"+average);
      
      s.close();
      
    }
    
}
