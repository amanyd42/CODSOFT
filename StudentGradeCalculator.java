import java.util.Scanner;

public class StudentGradeCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int subjects = 0;
        while (true) {
            System.out.print("Enter number of subjects: ");
            String line = sc.nextLine().trim();
            try {
                subjects = Integer.parseInt(line);
                if (subjects <= 0) {
                    System.out.println("Please enter a positive integer.");
                    continue;
                }
                break;
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a whole number.");
            }
        }

        double totalMarks = 0.0;
        for (int i = 1; i <= subjects; i++) {
            double marks = -1;
            while (true) {
                System.out.print("Enter marks for subject " + i + " (0-100): ");
                String s = sc.nextLine().trim();
                try {
                    marks = Double.parseDouble(s);
                    if (marks < 0 || marks > 100) {
                        System.out.println("Marks must be between 0 and 100.");
                        continue;
                    }
                    break;
                } catch (NumberFormatException e) {
                    System.out.println("Invalid number. Try again.");
                }
            }
            totalMarks += marks;
        }

        double average = totalMarks / subjects;

        String grade;
        if (average >= 90) grade = "A+";
        else if (average >= 80) grade = "A";
        else if (average >= 70) grade = "B";
        else if (average >= 60) grade = "C";
        else if (average >= 50) grade = "D";
        else grade = "F";

        System.out.println("\n=== Results ===");
        System.out.printf("Total Marks: %.2f%n", totalMarks);
        System.out.printf("Average Percentage: %.2f%%%n", average);
        System.out.println("Grade: " + grade);

        sc.close();
    }
}

