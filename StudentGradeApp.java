import java.util.Scanner;

public class StudentGradeApp {

    public static char calculateGrade(double average) {
        char grade;
        if (average >= 90) {
            grade = 'A';
        } else if (average >= 80 && average>90) {
            grade = 'B';
        } else if (average >= 70 && average>80) {
            grade = 'C';
        } else if (average >= 60 && average>70) {
            grade = 'D';
        } else {
            grade = 'F';
        }
        return grade;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter student name: ");
        String name = sc.nextLine();

        System.out.print("Enter number of subjects: ");
        int n = sc.nextInt();

        int[] marks = new int[n];
        int total = 0;

        for (int i = 0; i < n; i++) {
            System.out.print("Enter marks of subject " + (i + 1) + ": ");
            marks[i] = sc.nextInt();
            total += marks[i];
        }

        double average = total / (double) n;

        char grade = calculateGrade(average);

        // Output
        System.out.println("\n--- Grade Report ---");
        System.out.println("Student Name: " + name);
        System.out.println("Total Marks: " + total);
        System.out.println("Average: " + average);
        System.out.println("Grade: " + grade);
    }
}
