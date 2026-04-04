import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class StudentManagementSystem {
    static HashMap<String, String> students = new HashMap<>();

    static void addStudent(Scanner sc) {
        System.out.print("Enter student name: ");
        String name = sc.nextLine();
        System.out.print("Enter marks: ");
        String marks = sc.nextLine();
        students.put(name, marks);
        System.out.println("Student added successfully!\n");
    }

    static void viewStudents() {
        if (students.isEmpty()) {
            System.out.println("No student records found.\n");
        } else {
            System.out.println("\nStudent Records:");
            for (Map.Entry<String, String> entry : students.entrySet()) {
                System.out.println("Name: " + entry.getKey() + 
                                   " | Marks: " + entry.getValue());
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Exit");

            System.out.print("Enter choice: ");
            String choice = sc.nextLine();

            switch (choice) {
                case "1":
                    addStudent(sc);
                    break;
                case "2":
                    viewStudents();
                    break;
                case "3":
                    System.out.println("Exiting program...");
                    sc.close();
                    return;
                default:
                    System.out.println("Invalid choice!\n");
            }
        }
    }
}
