import java.util.List;
import java.util.Scanner;

/**
 * Console menu for the Student Management System.
 * Run it, then pick an option by number.
 */
public class Main {

    private static final Scanner scanner = new Scanner(System.in);
    private static final StudentManager manager = new StudentManager(new InMemoryStudentRepository());

    public static void main(String[] args) {
        loadSampleData();
        System.out.println("=== Student Management System ===");

        boolean running = true;
        while (running) {
            printMenu();
            int choice = readInt("Choose an option: ");
            try {
                switch (choice) {
                    case 1 -> addStudent();
                    case 2 -> printStudents(manager.getAllStudents());
                    case 3 -> System.out.println(manager.findStudent(readLine("Roll number: ")).displayInfo());
                    case 4 -> printStudents(manager.getStudentsByDepartment(readLine("Department: ")));
                    case 5 -> updateCgpa();
                    case 6 -> deleteStudent();
                    case 7 -> printReport();
                    case 0 -> running = false;
                    default -> System.out.println("Invalid option, try again.");
                }
            } catch (StudentNotFoundException | IllegalArgumentException e) {
                // Errors from validation or a missing roll number are shown, not crashed on.
                System.out.println("Error: " + e.getMessage());
            }
        }
        System.out.println("Goodbye!");
    }

    private static void printMenu() {
        System.out.println();
        System.out.println("1. Add student");
        System.out.println("2. View all students");
        System.out.println("3. Search by roll number");
        System.out.println("4. View students by department");
        System.out.println("5. Update CGPA");
        System.out.println("6. Delete student");
        System.out.println("7. Report (average CGPA, top students, total fees)");
        System.out.println("0. Exit");
    }

    private static void addStudent() {
        String type = readLine("Type (UG/PG): ").toUpperCase();
        String name = readLine("Name: ");
        String email = readLine("Email: ");
        String rollNo = readLine("Roll number: ");
        String department = readLine("Department: ");
        int year = readInt("Year: ");
        double cgpa = readDouble("CGPA: ");

        Student student;
        if (type.equals("PG")) {
            String topic = readLine("Research topic (optional): ");
            student = manager.addStudent(name, email, rollNo, department, year, cgpa, topic);
        } else if (type.equals("UG")) {
            student = manager.addStudent(name, email, rollNo, department, year, cgpa);
        } else {
            throw new IllegalArgumentException("Type must be UG or PG.");
        }
        System.out.println("Added: " + student.displayInfo());
    }

    private static void updateCgpa() throws StudentNotFoundException {
        String rollNo = readLine("Roll number: ");
        manager.findStudent(rollNo); // check it exists before asking for the new value
        manager.updateCgpa(rollNo, readDouble("New CGPA: "));
        System.out.println("CGPA updated.");
    }

    private static void deleteStudent() throws StudentNotFoundException {
        String rollNo = readLine("Roll number: ");
        String confirm = readLine("Delete " + rollNo.toUpperCase() + "? (y/n): ");
        if (confirm.equalsIgnoreCase("y")) {
            manager.deleteStudent(rollNo);
            System.out.println("Student deleted.");
        } else {
            System.out.println("Cancelled.");
        }
    }

    private static void printReport() {
        System.out.printf("Total students : %d%n", manager.getAllStudents().size());
        System.out.printf("Average CGPA   : %.2f%n", manager.getAverageCgpa());
        System.out.printf("Total fees     : Rs %,.0f%n", manager.getTotalFees());
        System.out.println("Top 3 by CGPA:");
        printStudents(manager.getTopStudents(3));
    }

    private static void printStudents(List<Student> students) {
        if (students.isEmpty()) {
            System.out.println("No students found.");
            return;
        }
        // Polymorphism: displayInfo() runs the UG or PG version for each student.
        students.forEach(s -> System.out.println(s.displayInfo()));
    }

    private static void loadSampleData() {
        manager.addStudent("Asha Rao", "asha@example.com", "CSE-101", "CSE", 3, 9.2);
        manager.addStudent("Ravi Kumar", "ravi@example.com", "ECE-102", "ECE", 2, 7.8);
        manager.addStudent("Neha Singh", "neha@example.com", "MT-201", "CSE", 1, 8.6, "Network Security");
    }

    // ---- input helpers: keep asking until the input is valid ----

    private static String readLine(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }

    private static int readInt(String prompt) {
        while (true) {
            try {
                return Integer.parseInt(readLine(prompt));
            } catch (NumberFormatException e) {
                System.out.println("Please enter a whole number.");
            }
        }
    }

    private static double readDouble(String prompt) {
        while (true) {
            try {
                return Double.parseDouble(readLine(prompt));
            } catch (NumberFormatException e) {
                System.out.println("Please enter a number, for example 8.5.");
            }
        }
    }
}
