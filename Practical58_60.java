
package jdbcpracticals;

import java.util.*;
import java.io.*;

public class Practical58_60 {

    // Generic Box Class
    static class Box<T> {
        T value;

        void set(T value) {
            this.value = value;
        }

        T get() {
            return value;
        }
    }

    // Generic Repository Class
    static class Repository<T> {
        ArrayList<T> list = new ArrayList<T>();

        void add(T data) {
            list.add(data);
        }

        T get(int index) {
            return list.get(index);
        }

        void display() {
            for (T data : list) {
                System.out.println(data);
            }
        }
    }

    // Student Class
    static class StudentData {
        int rollNo;
        String name;
        double marks;

        StudentData(int rollNo, String name, double marks) {
            this.rollNo = rollNo;
            this.name = name;
            this.marks = marks;
        }

        public String toString() {
            return rollNo + "," + name + "," + marks;
        }
    }

    public static void main(String[] args) {

        // 1. Generic Box
        Box<String> b1 = new Box<String>();
        b1.set("Hello Java");
        System.out.println("String Box: " + b1.get());

        Box<Integer> b2 = new Box<Integer>();
        b2.set(100);
        System.out.println("Integer Box: " + b2.get());

        // 2. Generic Repository
        Repository<String> repo = new Repository<String>();
        repo.add("Java");
        repo.add("Python");

        System.out.println("\nRepository Records:");
        repo.display();

        // 3. Create CSV File
        String fileName = "students.csv";

        try {
            FileWriter fw = new FileWriter(fileName);
            fw.write("1,Aman,85\n");
            fw.write("2,Riya,70\n");
            fw.write("3,Karan,90\n");
            fw.close();

            // 4. Read CSV File
            ArrayList<StudentData> students = new ArrayList<StudentData>();

            BufferedReader br = new BufferedReader(
                    new FileReader(fileName));

            String line;

            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");

                int roll = Integer.parseInt(data[0]);
                String name = data[1];
                double marks = Double.parseDouble(data[2]);

                students.add(new StudentData(roll, name, marks));
            }

            br.close();

            System.out.println("\nStudents From CSV:");
            for (StudentData s : students) {
                System.out.println(s);
            }

            // 5. Search Student
            int searchRoll = 2;
            StudentData found = null;

            for (StudentData s : students) {
                if (s.rollNo == searchRoll) {
                    found = s;
                    break;
                }
            }

            System.out.println("\nSearch Result:");
            if (found != null) {
                System.out.println(found);
            } else {
                System.out.println("Student Not Found");
            }

            // 6. Update Student Marks
            for (StudentData s : students) {
                if (s.rollNo == 2) {
                    s.marks = 95;
                }
            }

            // 7. Write Updated Records
            BufferedWriter bw = new BufferedWriter(
                    new FileWriter(fileName));

            for (StudentData s : students) {
                bw.write(s.toString());
                bw.newLine();
            }

            bw.close();

            System.out.println("\nUpdated Student Records:");
            for (StudentData s : students) {
                System.out.println(s);
            }

            System.out.println("\nFile Updated Successfully!");

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
