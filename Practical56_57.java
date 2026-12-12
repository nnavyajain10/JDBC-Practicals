
package jdbcpracticals;

import java.util.*;
import java.util.stream.*;


public class Practical56_57 {

    static class StudentData {
        int rollNo;
        String name;
        String course;
        double marks;

        StudentData(int rollNo, String name, String course, double marks) {
            this.rollNo = rollNo;
            this.name = name;
            this.course = course;
            this.marks = marks;
        }

        public String toString() {
            return rollNo + " " + name + " " + course + " " + marks;
        }
    }

    public static void main(String[] args) {

        ArrayList<StudentData> students = new ArrayList<>();

        students.add(new StudentData(1, "Aman", "Java", 85));
        students.add(new StudentData(2, "Riya", "Python", 45));
        students.add(new StudentData(3, "Karan", "Java", 70));
        students.add(new StudentData(4, "Neha", "Python", 90));
        students.add(new StudentData(5, "Raj", "Java", 35));

        System.out.println("All Students:");
        students.forEach(System.out::println);

        // 1. Collectors.toList()
        List<StudentData> studentList = students.stream()
                .collect(Collectors.toList());

        System.out.println("\nTotal Students: " + studentList.size());

        // 2. Collectors.toSet()
        Set<String> courses = students.stream()
                .map(s -> s.course)
                .collect(Collectors.toSet());

        System.out.println("\nCourses: " + courses);

        // 3. groupingBy()
        Map<String, List<StudentData>> groups = students.stream()
                .collect(Collectors.groupingBy(s -> s.course));

        System.out.println("\nStudents Grouped By Course:");
        System.out.println(groups);

        // 4. counting()
        Map<String, Long> count = students.stream()
                .collect(Collectors.groupingBy(
                        s -> s.course, Collectors.counting()));

        System.out.println("\nStudents Count By Course:");
        System.out.println(count);

        // 5. summingDouble()
        Map<String, Double> totalMarks = students.stream()
                .collect(Collectors.groupingBy(
                        s -> s.course,
                        Collectors.summingDouble(s -> s.marks)));

        System.out.println("\nTotal Marks By Course:");
        System.out.println(totalMarks);

        // 6. partitioningBy()
        Map<Boolean, List<StudentData>> result = students.stream()
                .collect(Collectors.partitioningBy(s -> s.marks >= 40));

        System.out.println("\nPassed Students:");
        System.out.println(result.get(true));

        System.out.println("\nFailed Students:");
        System.out.println(result.get(false));

        // 7. Average Marks
        double average = students.stream()
                .collect(Collectors.averagingDouble(s -> s.marks));

        System.out.println("\nAverage Marks: " + average);

        // 8. Minimum Marks
        double min = students.stream()
                .mapToDouble(s -> s.marks)
                .min().getAsDouble();

        System.out.println("Minimum Marks: " + min);

        // 9. Maximum Marks
        double max = students.stream()
                .mapToDouble(s -> s.marks)
                .max().getAsDouble();

        System.out.println("Maximum Marks: " + max);
    }
}
