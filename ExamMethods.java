package project;

import java.util.*;
import java.io.*;

public class ExamMethods {

    int[] rollNumbers = new int[100];
    String[] names = new String[100];

    int[] dsMarks = new int[100];
    int[] mathMarks = new int[100];
    int[] engMarks = new int[100];

    int studentCount = 0;

    LinkedList<String> revaluationRequests = new LinkedList<>();
    Stack<Integer> markStack = new Stack<>();

    Queue<Integer> resultQueue = new LinkedList<>();


    public void loadStudentsFromFile() {
        try {
            File file = new File("student.txt");

            if (!file.exists()) {
                System.out.println("Student file not found.");
                return;
            }

            Scanner reader = new Scanner(file);

            while (reader.hasNextLine()) {
                String line = reader.nextLine();
                String[] data = line.split(" ");

                rollNumbers[studentCount] = Integer.parseInt(data[0]);
                names[studentCount] = data[1];
                dsMarks[studentCount] = Integer.parseInt(data[2]);
                mathMarks[studentCount] = Integer.parseInt(data[3]);
                engMarks[studentCount] = Integer.parseInt(data[4]);

                studentCount++;
            }

            reader.close();
            System.out.println("Students loaded successfully.");

        } catch (Exception e) {
            System.out.println("Error reading student file.");
        }
    }


    public void writeStudentToFile(int roll, String name, int ds, int math, int eng) {
        try {
            FileWriter writer = new FileWriter("student.txt", true);
            writer.write(roll + " " + name + " " + ds + " " + math + " " + eng + "\n");
            writer.close();
        } catch (Exception e) {
            System.out.println("Error writing student to file.");
        }
    }


    public void updateFile() {
        try {
            FileWriter writer = new FileWriter("student.txt");

            for (int i = 0; i < studentCount; i++) {
                writer.write(
                        rollNumbers[i] + " " +
                        names[i] + " " +
                        dsMarks[i] + " " +
                        mathMarks[i] + " " +
                        engMarks[i] + "\n"
                );
            }

            writer.close();

        } catch (Exception e) {
            System.out.println("Error updating file.");
        }
    }



    public void print() {

        System.out.println("\n-------------------------------------------------------------");
        System.out.printf("%-10s %-15s %-5s %-5s %-5s %-7s\n",
                "Roll", "Name", "DS", "Math", "Eng", "Total");
        System.out.println("-------------------------------------------------------------");

        for (int i = 0; i < studentCount; i++) {

            int total = dsMarks[i] + mathMarks[i] + engMarks[i];

            System.out.printf("%-10d %-15s %-5d %-5d %-5d %-7d\n",
                    rollNumbers[i], names[i],
                    dsMarks[i], mathMarks[i], engMarks[i], total);
        }

        System.out.println("-------------------------------------------------------------");
    }


    public void registerNewStudent(int roll, String name) {

        rollNumbers[studentCount] = roll;
        names[studentCount] = name;

        dsMarks[studentCount] = 0;
        mathMarks[studentCount] = 0;
        engMarks[studentCount] = 0;

        writeStudentToFile(roll, name, 0, 0, 0);

        studentCount++;

        System.out.println("Student Registered Successfully.");
    }


    public void enterMarks(int roll, int Dsmarks, int Mathmark, int engmark) {

        for (int i = 0; i < studentCount; i++) {

            if (rollNumbers[i] == roll) {

                dsMarks[i] = Dsmarks;
                mathMarks[i] = Mathmark;
                engMarks[i] = engmark;

                markStack.push(roll);

                updateFile();

                System.out.println("Marks Entered Successfully.");
                return;
            }
        }

        System.out.println("Student Not Found.");
    }


    public void undoMarks() {

        if (!markStack.isEmpty()) {

            int roll = markStack.pop();

            for (int i = 0; i < studentCount; i++) {

                if (rollNumbers[i] == roll) {

                    dsMarks[i] = 0;
                    mathMarks[i] = 0;
                    engMarks[i] = 0;

                    updateFile();

                    System.out.println("Undo Successful for Roll: " + roll);
                    return;
                }
            }
        } else {
            System.out.println("Nothing to Undo.");
        }
    }


    public void searchStudent(int roll) {

        for (int i = 0; i < studentCount; i++) {

            if (rollNumbers[i] == roll) {

                System.out.println("\nStudent Found");
                System.out.println("Name: " + names[i]);
                System.out.println("DS Marks: " + dsMarks[i]);
                System.out.println("Math Marks: " + mathMarks[i]);
                System.out.println("English Marks: " + engMarks[i]);

                return;
            }
        }

        System.out.println("Student Not Found.");
    }


    public void searchStudentByName(String name) {

        boolean found = false;

        for (int i = 0; i < studentCount; i++) {

            if (names[i].equalsIgnoreCase(name)) {

                System.out.println("\nStudent Found");
                System.out.println("Roll: " + rollNumbers[i]);
                System.out.println("Name: " + names[i]);
                System.out.println("DS Marks: " + dsMarks[i]);
                System.out.println("Math Marks: " + mathMarks[i]);
                System.out.println("English Marks: " + engMarks[i]);

                found = true;
            }
        }

        if (!found) {
            System.out.println("Student Not Found.");
        }
    }


    public void rankStudents() {

        int[] total = new int[studentCount];

        for (int i = 0; i < studentCount; i++)
            total[i] = dsMarks[i] + mathMarks[i] + engMarks[i];

        for (int i = 0; i < studentCount - 1; i++) {
            for (int j = 0; j < studentCount - i - 1; j++) {

                if (total[j] < total[j + 1]) {

                    int tempTotal = total[j];
                    total[j] = total[j + 1];
                    total[j + 1] = tempTotal;

                    int tempRoll = rollNumbers[j];
                    rollNumbers[j] = rollNumbers[j + 1];
                    rollNumbers[j + 1] = tempRoll;

                    String tempName = names[j];
                    names[j] = names[j + 1];
                    names[j + 1] = tempName;

                    int tempDS = dsMarks[j];
                    dsMarks[j] = dsMarks[j + 1];
                    dsMarks[j + 1] = tempDS;

                    int tempMath = mathMarks[j];
                    mathMarks[j] = mathMarks[j + 1];
                    mathMarks[j + 1] = tempMath;

                    int tempEng = engMarks[j];
                    engMarks[j] = engMarks[j + 1];
                    engMarks[j + 1] = tempEng;
                }
            }
        }

        System.out.println("\nStudents Ranked by Total Marks:");
        print(); 
    }


    public void requestRevaluation(int roll) {
        revaluationRequests.add("Revaluation for Roll: " + roll);
        System.out.println("Revaluation Requested Successfully.");
    }



    public void requestResultPublishing(int roll) {

        for (int i = 0; i < studentCount; i++) {

            if (rollNumbers[i] == roll) {
                resultQueue.add(roll);
                System.out.println("Result Request Added.");
                return;
            }
        }

        System.out.println("Student Not Found.");
    }


    public void publishResults() {

        if (resultQueue.isEmpty()) {
            System.out.println("No pending result requests.");
            return;
        }

        int roll = resultQueue.poll();

        for (int i = 0; i < studentCount; i++) {

            if (rollNumbers[i] == roll) {

                System.out.println("\n===== RESULT =====");

                System.out.printf("%-10s %-15s %-5s %-5s %-5s %-7s\n",
                        "Roll", "Name", "DS", "Math", "Eng", "Total");

                int total = dsMarks[i] + mathMarks[i] + engMarks[i];

                System.out.printf("%-10d %-15s %-5d %-5d %-5d %-7d\n",
                        rollNumbers[i], names[i],
                        dsMarks[i], mathMarks[i], engMarks[i], total);

                return;
            }
        }
    }
}