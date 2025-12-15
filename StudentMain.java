import java.util.Scanner;

public class StudentMain {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StudentDAO dao = new StudentDAO();
        int choice;

        do {
            System.out.println("\n===== STUDENT MANAGEMENT SYSTEM =====");
            System.out.println("1. Insert Student");
            System.out.println("2. View All Students");
            System.out.println("3. Update Student Marks");
            System.out.println("4. Delete Student");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {

                case 1: // Insert
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Marks: ");
                    int marks = sc.nextInt();
                    sc.nextLine();
                    Student s = new Student(name, marks);
                    dao.insertStudent(s);
                    break;

                case 2: // View
                    dao.viewStudents();
                    break;

                case 3: // Update Marks
                    System.out.print("Enter Student ID to Update: ");
                    int updateId = sc.nextInt();
                    System.out.print("Enter New Marks: ");
                    int newMarks = sc.nextInt();
                    dao.updateStudentMarks(updateId, newMarks);
                    break;

                case 4: // Delete
                    System.out.print("Enter Student ID to Delete: ");
                    int deleteId = sc.nextInt();
                    dao.deleteStudent(deleteId);
                    break;

                case 5: // Exit
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }

        } while (choice != 5);

        sc.close();
    }
}
