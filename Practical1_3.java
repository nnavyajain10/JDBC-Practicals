
package jdbcpracticals;

import java.util.*;

class StudentRecord {
    int rollNo;
    String name;
    double marks;

    StudentRecord(int rollNo, String name, double marks) {
        this.rollNo = rollNo;
        this.name = name;
        this.marks = marks;
    }

    void display() {
        System.out.println(rollNo + "\t" + name + "\t" + marks);
    }
}

public class Practical1_3 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<StudentRecord> students = new ArrayList<>();
        HashSet<Integer> rollNumbers = new HashSet<>();

        int choice;

        do {
            System.out.println("\n--- Student Record Manager ---");
            System.out.println("1. Add Student");
            System.out.println("2. Display Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Sort by Marks");
            System.out.println("7. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter Roll Number: ");
                    int roll = sc.nextInt();
                    sc.nextLine();

                    if (rollNumbers.contains(roll)) {
                        System.out.println("Roll Number Already Exists!");
                        break;
                    }

                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Marks: ");
                    double marks = sc.nextDouble();

                    students.add(new StudentRecord(roll, name, marks));
                    rollNumbers.add(roll);

                    System.out.println("Student Added Successfully!");
                    break;

                case 2:
                    System.out.println("Roll No\tName\tMarks");

                    for (StudentRecord s : students) {
                        s.display();
                    }
                    break;

                case 3:
                    System.out.print("Enter Roll Number to Search: ");
                    int search = sc.nextInt();

                    boolean found = false;

                    for (StudentRecord s : students) {
                        if (s.rollNo == search) {
                            s.display();
                            found = true;
                            break;
                        }
                    }

                    if (!found) {
                        System.out.println("Student Not Found!");
                    }
                    break;

                case 4:
                    System.out.print("Enter Roll Number to Update: ");
                    int update = sc.nextInt();
                    sc.nextLine();

                    found = false;

                    for (StudentRecord s : students) {
                        if (s.rollNo == update) {
                            System.out.print("Enter New Name: ");
                            s.name = sc.nextLine();

                            System.out.print("Enter New Marks: ");
                            s.marks = sc.nextDouble();

                            System.out.println("Student Updated Successfully!");
                            found = true;
                            break;
                        }
                    }

                    if (!found) {
                        System.out.println("Student Not Found!");
                    }
                    break;

                case 5:
                    System.out.print("Enter Roll Number to Delete: ");
                    int delete = sc.nextInt();

                    found = false;

                    Iterator<StudentRecord> it = students.iterator();

                    while (it.hasNext()) {
                        StudentRecord s = it.next();

                        if (s.rollNo == delete) {
                            it.remove();
                            rollNumbers.remove(delete);
                            found = true;
                            break;
                        }
                    }

                    if (found) {
                        System.out.println("Student Deleted Successfully!");
                    } else {
                        System.out.println("Student Not Found!");
                    }
                    break;

                case 6:
                    students.sort(
                        Comparator.comparingDouble(s -> s.marks)
                    );

                    System.out.println("Students Sorted by Marks:");

                    for (StudentRecord s : students) {
                        s.display();
                    }
                    break;

                case 7:
                    System.out.println("Program Exited Successfully!");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 7);

        sc.close();
    }
}
