
import java.util.ArrayList;
import java.util.Scanner;

class Student {
    int id;
    String name;
    String course;
    double marks;

    Student(int id, String name, String course, double marks) {
        this.id = id;
        this.name = name;
        this.course = course;
        this.marks = marks;
    }

    void displayStudent() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Course: " + course);
        System.out.println("Marks: " + marks);
        System.out.println("---------------------------");
    }
}

public class Assignment1 {

    static ArrayList<Student> studentList = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    // Add Student
    public static void addStudent() {
        System.out.print("Enter Student ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Course Name: ");
        String course = sc.nextLine();

        System.out.print("Enter Student Marks: ");
        double marks = sc.nextDouble();

        Student s = new Student(id, name, course, marks);
        studentList.add(s);

        System.out.println("Student Record Added Successfully!\n");
    }

    // View Students
    public static void viewStudents() {
        if (studentList.isEmpty()) {
            System.out.println("No Student Records Found!\n");
            return;
        }

        System.out.println("\n----- Student Records -----");

        for (Student s : studentList) {
            s.displayStudent();
        }
    }

    // Update Student
    public static void updateStudent() {
        System.out.print("Enter Student ID to Update: ");
        int id = sc.nextInt();
        sc.nextLine();

        boolean found = false;

        for (Student s : studentList) {
            if (s.id == id) {

                System.out.print("Enter New Name: ");
                s.name = sc.nextLine();

                System.out.print("Enter New Course: ");
                s.course = sc.nextLine();

                System.out.print("Enter New Marks: ");
                s.marks = sc.nextDouble();

                System.out.println("Student Record Updated Successfully!\n");
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Student ID Not Found!\n");
        }
    }

    // Delete Student
    public static void deleteStudent() {
        System.out.print("Enter Student ID to Delete: ");
        int id = sc.nextInt();

        boolean found = false;

        for (Student s : studentList) {
            if (s.id == id) {
                studentList.remove(s);

                System.out.println("Student Record Deleted Successfully!\n");
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Student ID Not Found!\n");
        }
    }

    // Search Student
    public static void searchStudent() {
        sc.nextLine();

        System.out.print("Enter Student Name to Search: ");
        String searchName = sc.nextLine();

        boolean found = false;

        for (Student s : studentList) {
            if (s.name.equalsIgnoreCase(searchName)) {

                System.out.println("\nStudent Found:");
                s.displayStudent();
                found = true;
            }
        }

        if (!found) {
            System.out.println("Student Not Found!\n");
        }
    }

    // Main Method
    public static void main(String[] args) {

        int choice;

        do {

            System.out.println("===== Student Management System =====");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Update Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Search Student");
            System.out.println("6. Exit");

            System.out.print("Enter Your Choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    addStudent();
                    break;

                case 2:
                    viewStudents();
                    break;

                case 3:
                    updateStudent();
                    break;

                case 4:
                    deleteStudent();
                    break;

                case 5:
                    searchStudent();
                    break;

                case 6:
                    System.out.println("Exiting Program...");
                    break;

                default:
                    System.out.println("Invalid Choice! Please Try Again.\n");
            }

        } while (choice != 6);
    }
}