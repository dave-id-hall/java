/*
Name: David Hall
Course: Study.com Java Programming
Assignment: Quiz Grades Application

Description:
This program allows someone to enter up to 10 quiz grades.
It stores the grades in an array, calculates the average score,
and gives you your total grade.
*/

import java.util.InputMismatchException;
import java.util.Scanner;







public class QuizGradesApp {

    private static final int MAX_GRADES = 10;
    private static final int SENTINEL = 999;

    public static void main(String[] args) {
        printSpecifications();

        Scanner scanner = new Scanner(System.in);

        int[] grades = new int[MAX_GRADES];
        int count = 0;
        int total = 0;

        
        while (count < MAX_GRADES) {
            int grade = readGrade(scanner, count + 1);

            if (grade == SENTINEL) {
                break; 
            }

           
            if (grade < 0 || grade > 100) {
                System.out.println("Please enter a grade between 0 and 100, or 999 to quit.");
                continue;
            }

            grades[count] = grade;
            total += grade;
            count++;
        }

        // If no grades were entered, exit
        if (count == 0) {
            System.out.println("\nNo quiz grades were entered. Exiting program.");
            scanner.close();
            return;
        }

        // Step 4 Print all grades entered
        System.out.println("\nGrades entered:");
        printGrades(grades, count);

        // Step 5 Compute average
        double average = calculateAverage(total, count);
        System.out.printf("\nAverage score: %.2f%n", average);

        // step 6 Determine letter grade
        char letterGrade = getLetterGrade(average);
        System.out.println("Letter grade: " + letterGrade);

        scanner.close();
    }

    // Step 1: Method to print programming specifications
    private static void printSpecifications() {
        System.out.println("==============================================");
        System.out.println("Quiz Grades Program Specifications");
        System.out.println("==============================================");
        System.out.println("1) Enter up to 10 quiz scores (0 to 100).");
        System.out.println("2) Enter 999 to stop entering scores early.");
        System.out.println("3) The program stores scores in an array.");
        System.out.println("4) The program prints all scores entered.");
        System.out.println("5) The program calculates the average score.");
        System.out.println("6) The program displays the letter grade:");
        System.out.println("   A = 90-100");
        System.out.println("   B = 80-89");
        System.out.println("   C = 70-79");
        System.out.println("   D = 60-69");
        System.out.println("   F = 0-59");
        System.out.println("==============================================\n");
    }

    
    private static int readGrade(Scanner scanner, int gradeNumber) {
        while (true) {
            System.out.print("Enter quiz grade #" + gradeNumber + " (0-100) or 999 to quit: ");
            try {
                return scanner.nextInt();
            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Please enter a whole number.");
                scanner.next(); 
            }
        }
    }

    private static void printGrades(int[] grades, int count) {
        for (int i = 0; i < count; i++) {
            System.out.println("Grade " + (i + 1) + ": " + grades[i]);
        }
    }

    private static double calculateAverage(int total, int count) {
        return (double) total / count;
    }

    private static char getLetterGrade(double average) {
        if (average >= 90) return 'A';
        if (average >= 80) return 'B';
        if (average >= 70) return 'C';
        if (average >= 60) return 'D';
        return 'F';
    }
}