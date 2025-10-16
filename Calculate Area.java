package javaapplication9.questiontwo;

import java.util.Scanner;

public class JavaApplication9QuestionTwo {
    //Global variables
    static double Length;
    static double Height;
    static double Area;

    
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("Enter the length of the square ");
        Length = s.nextDouble();
        System.out.println("Enter the width of the square");
        Height = s.nextDouble();
        
        Area = Length + Height;
        System.out.println("The area is"+Area);
       
    
    }
    
}
