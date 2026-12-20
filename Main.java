import java.util.ArrayList;
import java.util.Scanner;

class Student {
    String name;
    int rollNumber;
    int[] marks;
    double average;
    char grade;

    Student(String name, int rollNumber, int[] marks) {
        this.name = name;
        this.rollNumber = rollNumber;
        this.marks = marks;

        calculateResult();
    }

    void calculateResult() {
        int total = 0;

        for (int mark : marks) {
            total += mark;
        }

        average = (double) total / marks.length;

        if (average >= 90) {
            grade = 'A';
        } else if (average >= 80) {
            grade = 'B';
        } else if (average >= 70) {
            grade = 'C';
        } else if (average >= 60) {
            grade = 'D';
        } else if (average >= 50) {
            grade = 'E';
        } else {
            grade = 'F';
        }
    }

    int getTotal() {
        int total = 0;

        for (int mark : marks) {
            total += mark;
        }

        return total;
    }

    void displayStudent() {
        System.out.println("----------------------------------------");
        System.out.println("Roll Number : " + rollNumber);
        System.out.println("Name        : " + name);

        System.out.print("Marks       : ");

        for (int mark : marks) {
            System.out.print(mark + " ");
        }

        System.out.println();
        System.out.println("Total       : " + getTotal());
        System.out.printf("Average     : %.2f%n", average);
        System.out.println("Grade       : " + grade);
    }
}

public class Main {

    static Scanner scanner = new Scanner(System.in);
    static ArrayList<Student> students = new ArrayList<>();

    static final int NUMBER_OF_SUBJECTS = 3;

    public static void main(String[] args) {

        int choice;

        do {
            displayMenu();

            System.out.print("Enter your choice: ");
            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {

                case 1:
                    addStudent();
                    break;

                case 2:
                    displayAllStudents();
                    break;

                case 3:
                    displaySummary();
                    break;

                case 4:
                    System.out.println("\nThank you for using Student Grade Tracker!");
                    break;

                default:
                    System.out.println("\nInvalid choice. Please try again.");
            }

        } while (choice != 4);

        scanner.close();
    }

    static void displayMenu() {

        System.out.println("\n========================================");
        System.out.println("       STUDENT GRADE TRACKER");
        System.out.println("========================================");
        System.out.println("1. Add Student");
        System.out.println("2. Display All Students");
        System.out.println("3. Display Summary Report");
        System.out.println("4. Exit");
        System.out.println("========================================");
    }

    static void addStudent() {

        System.out.println("\n----------- ADD STUDENT -----------");

        System.out.print("Enter student name: ");
        String name = scanner.nextLine();

        System.out.print("Enter roll number: ");
        int rollNumber = scanner.nextInt();

        int[] marks = new int[NUMBER_OF_SUBJECTS];

        for (int i = 0; i < NUMBER_OF_SUBJECTS; i++) {

            while (true) {

                System.out.print("Enter marks for Subject " + (i + 1) + " (0-100): ");
                int mark = scanner.nextInt();

                if (mark >= 0 && mark <= 100) {
                    marks[i] = mark;
                    break;
                } else {
                    System.out.println("Invalid marks! Please enter between 0 and 100.");
                }
            }
        }

        scanner.nextLine();

        Student student = new Student(name, rollNumber, marks);

        students.add(student);

        System.out.println("\nStudent added successfully!");
    }

    static void displayAllStudents() {

        if (students.isEmpty()) {
            System.out.println("\nNo student records available.");
            return;
        }

        System.out.println("\n========== ALL STUDENTS ==========");

        for (Student student : students) {
            student.displayStudent();
        }

        System.out.println("==================================");
    }

    static void displaySummary() {

        if (students.isEmpty()) {
            System.out.println("\nNo student records available.");
            return;
        }

        double totalAverage = 0;

        Student highestStudent = students.get(0);
        Student lowestStudent = students.get(0);

        for (Student student : students) {

            totalAverage += student.average;

            if (student.average > highestStudent.average) {
                highestStudent = student;
            }

            if (student.average < lowestStudent.average) {
                lowestStudent = student;
            }
        }

        double classAverage = totalAverage / students.size();

        System.out.println("\n========== SUMMARY REPORT ==========");

        System.out.println("Total Students : " + students.size());

        System.out.printf("Class Average  : %.2f%n", classAverage);

        System.out.println("\nHighest Average:");
        System.out.println("Name    : " + highestStudent.name);
        System.out.printf("Average : %.2f%n", highestStudent.average);

        System.out.println("\nLowest Average:");
        System.out.println("Name    : " + lowestStudent.name);
        System.out.printf("Average : %.2f%n", lowestStudent.average);

        System.out.println("====================================");
    }
}