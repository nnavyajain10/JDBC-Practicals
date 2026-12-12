
package jdbcpracticals;

import java.util.*;


public class Practical52_55 {

    public static void main(String[] args) {

        ArrayList<Integer> marks = new ArrayList<>(
            Arrays.asList(75, 90, 60, 85, 90, 45, 70, 95)
        );

        System.out.println("Original List: " + marks);

        // 1. filter()
        System.out.println("\nMarks greater than 70:");
        marks.stream()
             .filter(m -> m > 70)
             .forEach(System.out::println);

        // 2. map()
        System.out.println("\nMarks increased by 5:");
        marks.stream()
             .map(m -> m + 5)
             .forEach(System.out::println);

        // 3. sorted()
        System.out.println("\nSorted Marks:");
        marks.stream()
             .sorted()
             .forEach(System.out::println);

        // 4. distinct()
        System.out.println("\nDistinct Marks:");
        marks.stream()
             .distinct()
             .forEach(System.out::println);

        // 5. limit()
        System.out.println("\nFirst 3 Marks:");
        marks.stream()
             .limit(3)
             .forEach(System.out::println);

        // 6. skip()
        System.out.println("\nAfter Skipping First 2:");
        marks.stream()
             .skip(2)
             .forEach(System.out::println);

        // 7. count()
        long count = marks.stream().count();
        System.out.println("\nTotal Records: " + count);

        // 8. min()
        int min = marks.stream()
                       .min(Integer::compareTo)
                       .get();
        System.out.println("Minimum Marks: " + min);

        // 9. max()
        int max = marks.stream()
                       .max(Integer::compareTo)
                       .get();
        System.out.println("Maximum Marks: " + max);

        // 10. findFirst()
        int first = marks.stream()
                         .findFirst()
                         .get();
        System.out.println("First Record: " + first);

        // 11. anyMatch()
        boolean result = marks.stream()
                              .anyMatch(m -> m > 90);
        System.out.println("Any Marks Greater Than 90: " + result);

        // 12. reduce()
        int total = marks.stream()
                         .reduce(0, (a, b) -> a + b);
        System.out.println("Total Marks: " + total);

        // Comparing Stream with Loop
        int loopTotal = 0;

        for (int m : marks) {
            loopTotal += m;
        }

        System.out.println("\nTotal Using Loop: " + loopTotal);
        System.out.println("Total Using Stream: " + total);
    }
}
