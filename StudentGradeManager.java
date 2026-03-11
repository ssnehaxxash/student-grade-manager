import java.util.Scanner;

public class StudentGradeManager {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int n = scanner.nextInt();

        int[] marks = new int[n];
        int sum = 0;

        for (int i = 0; i < n; i++) {
            System.out.print("Enter marks for student " + (i + 1) + ": ");
            marks[i] = scanner.nextInt();
            sum += marks[i];
        }

        double average = (double) sum / n;

        System.out.println("\nStudent Marks:");
        for (int i = 0; i < n; i++) {
            System.out.println("Student " + (i + 1) + ": " + marks[i]);
        }

        System.out.println("\nAverage Marks: " + average);

        scanner.close();
    }
}