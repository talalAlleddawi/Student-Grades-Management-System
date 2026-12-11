package app;

import java.util.Locale;
import java.util.Scanner;

public class Main {

    private static final StudentManager manager = new StudentManager();
    private static final Scanner in = new Scanner(System.in);

    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        System.out.println("=== Student Grades Management System ===");

        boolean running = true;
        while (running) {
            printMenu();
            String choice = readLine("Choose an option: ");
            System.out.println();
            switch (choice) {
                case "1":
                    addStudent();
                    break;
                case "2":
                    displayAll();
                    break;
                case "3":
                    searchStudent();
                    break;
                case "4":
                    removeStudent();
                    break;
                case "5":
                    showStatistics();
                    break;
                case "6":
                    showCategories();
                    break;
                case "7":
                    showChart();
                    break;
                case "8":
                    checkGrade();
                    break;
                case "9":
                    clearAllData();
                    break;
                case "10":
                    running = false;
                    System.out.println("Goodbye!");
                    break;
                default:
                    System.out.println("Invalid option. Please choose a number from the menu.");
            }
        }
    }

    // ---------- menu ----------
    private static void printMenu() {
        System.out.println();
        System.out.println("-------------------- MENU --------------------");
        System.out.println(" 1. Add a new student");
        System.out.println(" 2. Display all students (table)");
        System.out.println(" 3. Search for a student by ID");
        System.out.println(" 4. Remove a student");
        System.out.println(" 5. Statistics (total, average, highest, lowest)");
        System.out.println(" 6. Number of students in each category");
        System.out.println(" 7. Grade distribution chart");
        System.out.println(" 8. Check a grade (ArrayBag contains / frequencyOf)");
        System.out.println(" 9. Clear all data (delete all students)");
        System.out.println(" 10. Exit");
        System.out.println("----------------------------------------------");
    }

    // ---------- actions ----------
    private static void addStudent() {
        String id = readLine("Student ID   : ");
        String name = readLine("Student Name : ");
        String grade = readLine("Grade (0-100): ");

        String error = manager.addStudent(id, name, grade);
        if (error != null) {
            System.out.println("ERROR: " + error);
            return;
        }
        System.out.println("Student added successfully.");
        showStatistics();          // statistics are updated after every change
        showCategories();
        showChart();
    }

    private static void displayAll() {
        if (manager.getCount() == 0) {
            System.out.println("No student records to display.");
            return;
        }
        printTableHeader();
        for (int i = 0; i < manager.getCount(); i++) {
            printRow(i);
        }
        printLine();
    }

    private static void searchStudent() {
        String id = readLine("Enter Student ID to search: ");
        if (id.isEmpty()) {
            System.out.println("ERROR: Student ID cannot be empty.");
            return;
        }
        int index = manager.indexOfId(id);
        if (index == -1) {
            System.out.println("Student with ID " + id + " was not found.");
            return;
        }
        System.out.println("Student found:");
        printTableHeader();
        printRow(index);
        printLine();
    }

    private static void removeStudent() {
        String id = readLine("Enter Student ID to remove: ");
        if (id.isEmpty()) {
            System.out.println("ERROR: Student ID cannot be empty.");
            return;
        }
        if (!manager.removeStudent(id)) {
            System.out.println("ERROR: Cannot remove. Student ID " + id + " does not exist.");
            return;
        }
        System.out.println("Student " + id + " removed successfully.");
        showStatistics();
        showCategories();
        showChart();
    }

    private static void showStatistics() {
        System.out.println("---------------- Statistics ----------------");
        System.out.println("Total students : " + manager.getCount());
        if (manager.getCount() == 0) {
            System.out.println("Average        : N/A");
            System.out.println("Highest grade  : N/A");
            System.out.println("Lowest grade   : N/A");
        } else {
            System.out.printf("Average        : %.2f%n", manager.getAverage());
            System.out.printf("Highest grade  : %.2f%n", manager.getHighest());
            System.out.printf("Lowest grade   : %.2f%n", manager.getLowest());
        }
        System.out.println("--------------------------------------------");
    }

    private static void showCategories() {
        System.out.println("------------ Students per category ---------");
        for (int i = 0; i < StudentManager.CATEGORY_NAMES.length; i++) {
            System.out.printf("%-10s : %d%n", StudentManager.CATEGORY_NAMES[i], manager.getCategoryCount(i));
        }
        System.out.println("--------------------------------------------");
    }

    private static void showChart() {
        System.out.println("---------- Grade Distribution Chart --------");
        if (manager.getCount() == 0) {
            System.out.println("(no data)");
            System.out.println("--------------------------------------------");
            return;
        }
        for (int i = 0; i < StudentManager.CATEGORY_NAMES.length; i++) {
            int count = manager.getCategoryCount(i);
            StringBuilder bar = new StringBuilder();
            for (int j = 0; j < count; j++) {
                bar.append('#');
            }
            System.out.printf("%-10s | %s %d%n", StudentManager.CATEGORY_NAMES[i], bar, count);
        }
        System.out.println("--------------------------------------------");
    }

    private static void checkGrade() {
        String text = readLine("Enter a grade to check: ");
        double grade;
        try {
            grade = Double.parseDouble(text);
        } catch (NumberFormatException e) {
            System.out.println("ERROR: Please enter a valid number (example: 85 or 99.9).");
            return;
        }
        if (manager.bagIsEmpty()) {
            System.out.println("The ArrayBag is empty.");
            return;
        }
        System.out.println("contains(" + grade + ")    = " + manager.containsGrade(grade));
        System.out.println("frequencyOf(" + grade + ") = " + manager.frequencyOfGrade(grade));
        System.out.println("Bag size = " + manager.bagSize());
    }

    private static void clearAllData() {
        if (manager.getCount() == 0) {
            System.out.println("There is no data to clear.");
            return;
        }
        String answer = readLine("This will delete all " + manager.getCount()
                + " student record(s). Are you sure? (y/n): ");
        if (!answer.equalsIgnoreCase("y")) {
            System.out.println("Cancelled. No data was deleted.");
            return;
        }
        manager.clearAll();
        System.out.println("All data has been cleared.");
        showStatistics();
        showCategories();
        showChart();
    }

    // ---------- helpers ----------
    private static String readLine(String prompt) {
        System.out.print(prompt);
        if (!in.hasNextLine()) {
            System.exit(0);
        }
        return in.nextLine().trim();
    }

    private static void printLine() {
        System.out.println("+------------+----------------------+---------+------------+");
    }

    private static void printTableHeader() {
        printLine();
        System.out.printf("| %-10s | %-20s | %-7s | %-10s |%n", "Student ID", "Name", "Grade", "Category");
        printLine();
    }

    private static void printRow(int i) {
        double g = manager.getGrade(i);
        System.out.printf("| %-10s | %-20s | %-7.2f | %-10s |%n",
                manager.getId(i), manager.getName(i), g, categoryOf(g));
    }

    private static String categoryOf(double g) {
        if (g < 60) {
            return "Fail";
        }
        if (g < 70) {
            return "Pass";
        }
        if (g < 80) {
            return "Good";
        }
        if (g < 90) {
            return "Very Good";
        }
        return "Excellent";
    }
}
