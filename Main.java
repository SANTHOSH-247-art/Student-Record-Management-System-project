import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        StudentManager manager = new StudentManager();
        boolean running = true;

        System.out.println("Welcome to Student Record Management System");

        while (running) {
            printMenu();
            int choice = readInt(scanner, "Enter your choice: ");

            switch (choice) {
                case 1:
                    addStudentMenu(scanner, manager);
                    break;
                case 2:
                    manager.displayAllStudents();
                    break;
                case 3:
                    searchStudentMenu(scanner, manager);
                    break;
                case 4:
                    updateStudentMenu(scanner, manager);
                    break;
                case 5:
                    deleteStudentMenu(scanner, manager);
                    break;
                case 6:
                    calculateAverageMenu(manager);
                    break;
                case 7:
                    manager.sortStudentsByMarks();
                    break;
                case 8:
                    manager.saveToFile();
                    System.out.println("Records saved. Exiting program.");
                    running = false;
                    break;
                default:
                    System.out.println("Invalid choice. Please select a number between 1 and 8.");
            }
        }

        scanner.close();
    }

    private static void printMenu() {
        System.out.println("\n===== Student Record Management System =====");
        System.out.println("1. Add Student");
        System.out.println("2. Display All Students");
        System.out.println("3. Search Student by ID");
        System.out.println("4. Update Student Details");
        System.out.println("5. Delete Student Record");
        System.out.println("6. Calculate Average Marks");
        System.out.println("7. Sort Students by Marks");
        System.out.println("8. Save and Exit");
    }

    private static void addStudentMenu(Scanner scanner, StudentManager manager) {
        try {
            int id = readPositiveInt(scanner, "Enter Student ID: ");
            String name = readValidText(scanner, "Enter Name: ");
            int age = readPositiveInt(scanner, "Enter Age: ");
            String department = readValidText(scanner, "Enter Department: ");
            double marks = readValidMarks(scanner, "Enter Marks: ");

            manager.addStudent(id, name, age, department, marks);
            System.out.println("Student added successfully.");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void searchStudentMenu(Scanner scanner, StudentManager manager) {
        int id = readPositiveInt(scanner, "Enter Student ID to search: ");
        try {
            Student student = manager.searchStudent(id);
            student.displayDetails("\n--- Student Found ---");
        } catch (StudentNotFoundException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void updateStudentMenu(Scanner scanner, StudentManager manager) {
        int id = readPositiveInt(scanner, "Enter Student ID to update: ");
        try {
            manager.searchStudent(id);
            String name = readValidText(scanner, "Enter New Name: ");
            int age = readPositiveInt(scanner, "Enter New Age: ");
            String department = readValidText(scanner, "Enter New Department: ");
            double marks = readValidMarks(scanner, "Enter New Marks: ");

            manager.updateStudent(id, name, age, department, marks);
            System.out.println("Student record updated successfully.");
        } catch (StudentNotFoundException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void deleteStudentMenu(Scanner scanner, StudentManager manager) {
        int id = readPositiveInt(scanner, "Enter Student ID to delete: ");
        try {
            manager.deleteStudent(id);
            System.out.println("Student record deleted successfully.");
        } catch (StudentNotFoundException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void calculateAverageMenu(StudentManager manager) {
        if (!manager.hasStudents()) {
            System.out.println("No student records available to calculate average marks.");
            return;
        }
        double average = manager.calculateAverageMarks();
        System.out.printf("Average Marks: %.2f%n", average);
    }

    private static int readInt(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a valid integer.");
            }
        }
    }

    private static int readPositiveInt(Scanner scanner, String prompt) {
        while (true) {
            int value = readInt(scanner, prompt);
            if (value > 0) {
                return value;
            }
            System.out.println("Value must be greater than 0.");
        }
    }

    private static double readValidMarks(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                double marks = Double.parseDouble(input);
                if (marks >= 0 && marks <= 100) {
                    return marks;
                }
                System.out.println("Marks must be between 0 and 100.");
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a valid number.");
            }
        }
    }

    private static String readValidText(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            if (input.isEmpty()) {
                System.out.println("Input cannot be empty.");
            } else if (input.contains(",")) {
                System.out.println("Input cannot contain commas.");
            } else {
                return input;
            }
        }
    }
}
