package com.First;

import java.util.*;

class StudentInfo {

    int rollNo;
    String name;
    String course;

    // Constructor
    StudentInfo(int rollNo, String name, String course) {
        this.rollNo = rollNo;
        this.name = name;
        this.course = course;
    }

    // Display student details
    void display() {
        System.out.println(rollNo + " " + name + " " + course);
    }
}

public class smartattendance {

    static Vector<StudentInfo> students = new Vector<>();

    static HashSet<Integer> rollNumbers = new HashSet<>();

    static HashMap<Integer, ArrayList<String>> attendance = new HashMap<>();

    static Scanner sc = new Scanner(System.in);

    // Add Student
    static void addStudent() {

        System.out.print("Enter Roll No: ");
        int roll = sc.nextInt();
        sc.nextLine();

        if (rollNumbers.contains(roll)) {
            System.out.println("Roll number already exists");
            return;
        }

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Course: ");
        String course = sc.nextLine();

        students.add(new StudentInfo(roll, name, course));

        rollNumbers.add(roll);

        attendance.put(roll, new ArrayList<String>());

        System.out.println("Student Added Successfully");
    }

    // View Students
    static void viewStudents() {

        if (students.isEmpty()) {
            System.out.println("No Students Available");
            return;
        }

        for (StudentInfo s : students) {
            s.display();
        }
    }

    // Search Student
    static void searchStudent() {

        System.out.print("Enter Roll No: ");
        int roll = sc.nextInt();

        for (StudentInfo s : students) {

            if (s.rollNo == roll) {
                s.display();
                return;
            }
        }

        System.out.println("Student Not Found");
    }

    // Delete Student
    static void deleteStudent() {

        System.out.print("Enter Roll No: ");
        int roll = sc.nextInt();

        boolean removed = students.removeIf(s -> s.rollNo == roll);

        if (removed) {

            rollNumbers.remove(roll);
            attendance.remove(roll);

            System.out.println("Student Deleted Successfully");

        } else {
            System.out.println("Student Not Found");
        }
    }

    // Mark Attendance
    static void markAttendance() {

        System.out.print("Enter Roll No: ");
        int roll = sc.nextInt();

        if (!attendance.containsKey(roll)) {
            System.out.println("Student Not Found");
            return;
        }

        System.out.print("Enter P for Present or A for Absent: ");

        String status = sc.next().toUpperCase();

        if (status.equals("P") || status.equals("A")) {

            attendance.get(roll).add(status);

            System.out.println("Attendance Marked Successfully");

        } else {

            System.out.println("Invalid Status");
        }
    }

    // View Attendance
    static void viewAttendance() {

        System.out.print("Enter Roll No: ");
        int roll = sc.nextInt();

        if (attendance.containsKey(roll)) {

            System.out.println("Attendance: " + attendance.get(roll));

        } else {

            System.out.println("Student Not Found");
        }
    }

    // Attendance Percentage
    static void percentage() {

        System.out.print("Enter Roll No: ");
        int roll = sc.nextInt();

        if (!attendance.containsKey(roll)) {
            System.out.println("Student Not Found");
            return;
        }

        ArrayList<String> records = attendance.get(roll);

        int total = records.size();

        int present = Collections.frequency(records, "P");

        if (total == 0) {

            System.out.println("No Attendance Records");
            return;
        }

        double percent = (present * 100.0) / total;

        System.out.println("Attendance: " + percent + "%");
    }

    // Main Method
    public static void main(String[] args) {

        while (true) {

            System.out.println("\n===== STUDENT ATTENDANCE SYSTEM =====");

            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Search Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Mark Attendance");
            System.out.println("6. View Attendance");
            System.out.println("7. Attendance Percentage");
            System.out.println("8. Exit");

            System.out.print("Enter Choice: ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    addStudent();
                    break;

                case 2:
                    viewStudents();
                    break;

                case 3:
                    searchStudent();
                    break;

                case 4:
                    deleteStudent();
                    break;

                case 5:
                    markAttendance();
                    break;

                case 6:
                    viewAttendance();
                    break;

                case 7:
                    percentage();
                    break;

                case 8:
                    System.out.println("Thank You!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid Choice");
            }
        }
    }
              }
