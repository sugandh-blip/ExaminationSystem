package project;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ExamMethods system = new ExamMethods();

        system.loadStudentsFromFile();

        int choice;

        do {

            System.out.println("\n===== STUDENT EXAMINATION MANAGEMENT SYSTEM =====");
            System.out.println("1. Register new Student");
            System.out.println("2. Update Marks");
            System.out.println("3. Undo Marks Entry");
            System.out.println("4. Search Student by Roll");
            System.out.println("5. Search Student by Name");
            System.out.println("6. Rank Students");
            System.out.println("7. Request Revaluation");
            System.out.println("8. Request Result Publishing");
            System.out.println("9. Publish Next Result");
            System.out.println("10. Print all student data");
            System.out.println("11. Exit");

            System.out.print("Enter Choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter Roll Number: ");
                    int roll = sc.nextInt();

                    System.out.print("Enter Name: ");
                    String name = sc.next();

                    system.registerNewStudent(roll, name);
                    break;

                case 2:
                    System.out.print("Enter Roll Number: ");
                    int r = sc.nextInt();

                    System.out.print("DS Marks: ");
                    int ds = sc.nextInt();

                    System.out.print("Math Marks: ");
                    int math = sc.nextInt();

                    System.out.print("English Marks: ");
                    int eng = sc.nextInt();

                    system.enterMarks(r, ds, math, eng);
                    break;

                case 3:
                    system.undoMarks();
                    break;

                case 4:
                    System.out.print("Enter Roll: ");
                    system.searchStudent(sc.nextInt());
                    break;

                case 5:
                    System.out.print("Enter Name: ");
                    system.searchStudentByName(sc.next());
                    break;

                case 6:
                    system.rankStudents();
                    break;

                case 7:
                    System.out.print("Enter Roll: ");
                    system.requestRevaluation(sc.nextInt());
                    break;

                case 8:
                    System.out.print("Enter Roll: ");
                    system.requestResultPublishing(sc.nextInt());
                    break;

                case 9:
                    system.publishResults();
                    break;

                case 10:
                    system.print();
                    break;

                case 11:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid Choice.");
            }

        } while (choice != 11);

        sc.close();
    }
}