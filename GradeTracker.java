import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/** Console-based Student Grade Tracker. */
public class GradeTracker {
    private static final List<Student> students = new ArrayList<>();
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("=== Student Grade Tracker ===");
        boolean running = true;
        while (running) {
            printMenu();
            int choice = readInt("Choose an option: ");
            switch (choice) {
                case 1 -> addStudent();
                case 2 -> addGradeToStudent();
                case 3 -> viewSummaryReport();
                case 4 -> viewClassStatistics();
                case 5 -> running = false;
                default -> System.out.println("Invalid option. Try again.");
            }
        }
        System.out.println("Goodbye!");
    }

    private static void printMenu() {
        System.out.println("\n1. Add student");
        System.out.println("2. Add grade to a student");
        System.out.println("3. View summary report");
        System.out.println("4. View class statistics");
        System.out.println("5. Exit");
    }

    private static void addStudent() {
        System.out.print("Enter student name: ");
        String name = scanner.nextLine().trim();
        if (name.isEmpty()) {
            System.out.println("Name cannot be empty.");
            return;
        }
        if (findStudent(name) != null) {
            System.out.println("Student already exists.");
            return;
        }
        students.add(new Student(name));
        System.out.println("Added " + name + ".");
    }

    private static void addGradeToStudent() {
        if (students.isEmpty()) {
            System.out.println("No students yet. Add one first.");
            return;
        }
        System.out.print("Enter student name: ");
        Student s = findStudent(scanner.nextLine().trim());
        if (s == null) {
            System.out.println("Student not found.");
            return;
        }
        double grade = readGrade("Enter grade (0-100): ");
        s.addGrade(grade);
        System.out.println("Grade added for " + s.getName() + ".");
    }

    private static void viewSummaryReport() {
        if (students.isEmpty()) {
            System.out.println("No students to report.");
            return;
        }
        System.out.println("\n--- Summary Report ---");
        System.out.printf("%-15s %-8s %-8s %-8s %-6s%n", "Name", "Average", "Highest", "Lowest", "Grade");
        for (Student s : students) {
            if (s.hasGrades()) {
                System.out.printf("%-15s %-8.2f %-8.2f %-8.2f %-6s%n",
                        s.getName(), s.getAverage(), s.getHighest(), s.getLowest(), s.getLetterGrade());
            } else {
                System.out.printf("%-15s %s%n", s.getName(), "No grades yet");
            }
        }
    }

    private static void viewClassStatistics() {
        double total = 0, high = Double.NEGATIVE_INFINITY, low = Double.POSITIVE_INFINITY;
        int count = 0;
        String highName = "", lowName = "";
        for (Student s : students) {
            for (double g : s.getGrades()) {
                total += g;
                count++;
                if (g > high) { high = g; highName = s.getName(); }
                if (g < low) { low = g; lowName = s.getName(); }
            }
        }
        if (count == 0) {
            System.out.println("No grades recorded yet.");
            return;
        }
        System.out.println("\n--- Class Statistics ---");
        System.out.printf("Total grades : %d%n", count);
        System.out.printf("Class average: %.2f%n", total / count);
        System.out.printf("Highest score: %.2f (%s)%n", high, highName);
        System.out.printf("Lowest score : %.2f (%s)%n", low, lowName);
    }

    private static Student findStudent(String name) {
        for (Student s : students) {
            if (s.getName().equalsIgnoreCase(name)) return s;
        }
        return null;
    }

    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }

    private static double readGrade(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                double g = Double.parseDouble(scanner.nextLine().trim());
                if (g >= 0 && g <= 100) return g;
                System.out.println("Grade must be between 0 and 100.");
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }
}
