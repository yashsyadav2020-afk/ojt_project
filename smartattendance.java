package com.First;

import java.util.*;

public class smartattendance {

    static Vector<StudentInfo> students = new Vector<>();
    static HashSet<Integer> rollNumbers = new HashSet<>();
    static HashMap<Integer, ArrayList<String>> attendance = new HashMap<>();
    static HashMap<String, Teacher> teachers = new HashMap<>();

    static Scanner sc = new Scanner(System.in);
    static Teacher loggedInTeacher = null;

    static void addTeacherAccounts() {
        teachers.put("T101",
            new Teacher("T101", "Rahul", "teach123"));

        teachers.put("T102",
            new Teacher("T102", "Amit", "amit123"));
    }

    static void teacherLogin() {
        System.out.print("Enter Teacher ID: ");
        String id = sc.nextLine();

        System.out.print("Enter Password: ");
        String pass = sc.nextLine();

        Teacher t = teachers.get(id);

        if (t != null && t.password.equals(pass)) {
            loggedInTeacher = t;
            System.out.println("Welcome " + t.name);
        } else {
            System.out.println("Invalid Teacher Details");
        }
    }

    static void addStudent() {
        System.out.print("Enter Roll No: ");
        int roll = sc.nextInt();
        sc.nextLine();

        if (rollNumbers.contains(roll)) {
            System.out.println("Roll Number Already Exists");
            return;
        }

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Course: ");
        String course = sc.nextLine();

        students.add(new StudentInfo(roll, name, course));
        rollNumbers.add(roll);
        attendance.put(roll, new ArrayList<>());

        System.out.println("Student Added Successfully");
    }

    static void viewStudents() {
        if (students.isEmpty()) {
            System.out.println("No Students Available");
            return;
        }

        for (StudentInfo s : students) {
            s.display();
        }
    }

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

    static void deleteStudent() {
        System.out.print("Enter Roll No: ");
        int roll = sc.nextInt();

        boolean removed = students.removeIf(s -> s.rollNo == roll);

        if (removed) {
            rollNumbers.remove(roll);
            attendance.remove(roll);
            System.out.println("Student Deleted");
        } else {
            System.out.println("Student Not Found");
        }
    }

    static void markAttendance() {
        if (loggedInTeacher == null) {
            System.out.println("Please Login First");
            return;
        }

        System.out.print("Enter Student Roll No: ");
        int roll = sc.nextInt();

        if (!attendance.containsKey(roll)) {
            System.out.println("Student Not Found");
            return;
        }

        System.out.print("Enter P for Present or A for Absent: ");
        String status = sc.next().toUpperCase();

        if (status.equals("P") || status.equals("A")) {
            attendance.get(roll).add(status);
            System.out.println("Attendance Marked By: "
                    + loggedInTeacher.name);
        } else {
            System.out.println("Invalid Status");
        }
    }

    static void viewAttendance() {
        System.out.print("Enter Roll No: ");
        int roll = sc.nextInt();

        if (attendance.containsKey(roll)) {
            System.out.println(attendance.get(roll));
        } else {
            System.out.println("Student Not Found");
        }
    }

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

    public static void main(String[] args) {
        addTeacherAccounts();

        while (true) {
            System.out.println("\n===== SMART ATTENDANCE TRACKER =====");
            System.out.println("1. Teacher Login");
            System.out.println("2. Add Student");
            System.out.println("3. View Students");
            System.out.println("4. Search Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Mark Attendance");
            System.out.println("7. View Attendance");
            System.out.println("8. Attendance Percentage");
            System.out.println("9. Teacher Logout");
            System.out.println("10. Exit");

            System.out.print("Enter Choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    teacherLogin();
                    break;

                case 2:
                    addStudent();
                    break;

                case 3:
                    viewStudents();
                    break;

                case 4:
                    searchStudent();
                    break;

                case 5:
                    deleteStudent();
                    break;

                case 6:
                    markAttendance();
                    break;

                case 7:
                    viewAttendance();
                    break;

                case 8:
                    percentage();
                    break;

                case 9:
                    loggedInTeacher = null;
                    System.out.println("Teacher Logged Out");
                    break;

                case 10:
                    System.out.println("Thank You!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid Choice");
            }
        }
    }
            }
