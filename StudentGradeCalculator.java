package student;

import java.util.Scanner;

public class StudentGradeCalculator {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter marks for 5 subjects (out of 100):");

        System.out.print("Subject 1: ");
        int s1 = sc.nextInt();

        System.out.print("Subject 2: ");
        int s2 = sc.nextInt();

        System.out.print("Subject 3: ");
        int s3 = sc.nextInt();

        System.out.print("Subject 4: ");
        int s4 = sc.nextInt();

        System.out.print("Subject 5: ");
        int s5 = sc.nextInt();

        int total = s1 + s2 + s3 + s4 + s5;
        double percentage = total / 5.0;
        char grade;

        if (percentage >= 85) {
            grade = 'A';
        } else if (percentage >= 70) {
            grade = 'B';
        } else if (percentage >= 55) {
            grade = 'C';
        } else if (percentage >= 40) {
            grade = 'D';
        } else {
            grade = 'F';
        }
        System.out.println("\n--- Result ---");
        System.out.println("Total Marks = " + total + "/500");
        System.out.println("Percentage  = " + percentage + "%");
        System.out.println("Grade       = " + grade);

        sc.close();
}
}


