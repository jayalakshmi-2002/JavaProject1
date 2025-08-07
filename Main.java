package placement;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        int choice;
        Scanner scan = new Scanner(System.in);
        ArrayList<Student> studentList = new ArrayList<>();
        ArrayList<Student> duplicateNameList = new ArrayList<>();

        do {
            System.out.println("\n--- Student Management System ---");
            System.out.println("1. Enter Student Details");
            System.out.println("2. Display All Student Details");
            System.out.println("3. Search Student by Name");
            System.out.println("4. Display Duplicate Name Students");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            choice = scan.nextInt();
            scan.nextLine();  

            switch (choice) {
                case 1:
                    System.out.print("Enter student name: ");
                    String name = scan.nextLine();
                    System.out.print("Enter roll number: ");
                    int rollNo = scan.nextInt();
                    scan.nextLine(); // Consume newline
                    System.out.print("Enter department: ");
                    String dept = scan.nextLine();

                    Student newStudent = new Student(name, rollNo, dept);

                    int nameCount = 0;
                    for (Student s : studentList) {
                        if (s.getName().equalsIgnoreCase(name)) {
                            nameCount++;
                        }
                    }
                    if (nameCount > 0) {
                        duplicateNameList.add(newStudent);
                    }

                    studentList.add(newStudent);
                    System.out.println("Student added successfully!");
                    break;

                case 2:
                    if (studentList.isEmpty()) {
                        System.out.println("No student records found.");
                    } else {
                        System.out.println("\n--- All Student Details ---");
                        for (Student s : studentList) {
                            System.out.println(s);
                        }
                    }
                    break;

                case 3:
                    System.out.print("Enter name to search: ");
                    String searchName = scan.nextLine();
                    boolean found = false;
                    for (Student s : studentList) {
                        if (s.getName().equalsIgnoreCase(searchName)) {
                            System.out.println(s);
                            found = true;
                        }
                    }
                    if (!found) {
                        System.out.println("No student found with the name: " + searchName);
                    }
                    break;

                case 4:
                    if (duplicateNameList.isEmpty()) {
                        System.out.println("No duplicate name records found.");
                    } else {
                        System.out.println("\n--- Students with Duplicate Names ---");
                        for (Student s : duplicateNameList) {
                            System.out.println(s);
                        }
                    }
                    break;

                case 5:
                    System.out.println("Exiting... Thank you!");
                    break;

                default:
                    System.out.println("Invalid choice! Please enter a number between 1 and 5.");
            }

        } while (choice != 5);

        scan.close();
    }
}

class Student {
    private String name;
    private int rollNo;
    private String department;

    public Student(String name, int rollNo, String department) {
        this.name = name;
        this.rollNo = rollNo;
        this.department = department;
    }

   
    public String getName() {
        return name;
    }

    public int getRollNo() {
        return rollNo;
    }

    public String getDepartment() {
        return department;
    }
   
    public String toString() {
        return "Name: " + name + " | Roll No: " + rollNo + " | Department: " + department;
    }
}
