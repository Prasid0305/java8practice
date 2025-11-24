package lambda_expression.streamAPI;

import java.util.*;
import java.util.stream.*;

class StreamPractice1 {
    public static void main(String[] args) {

        List<Integer> numbers = Arrays.asList(10, 5, 20, 25, 3, 40, 12);

        // 1. Filter even numbers
        List<Integer> evens = numbers.stream()
                .filter(n -> n % 2 == 0)
                .collect(Collectors.toList());

        System.out.println("Even Numbers: " + evens);

        // 2. Square the numbers (map)
        List<Integer> squares = numbers.stream()
                .map(n -> n * n)
                .collect(Collectors.toList());
        System.out.println("Squares: " + squares);

        // 3. Sorted descending
        List<Integer> sortedDesc = numbers.stream()
                .sorted((a, b) -> b - a)
                .collect(Collectors.toList());
        System.out.println("Sorted Desc: " + sortedDesc);

        // 4. Count > 10
        long count = numbers.stream()
                .filter(n -> n > 10)
                .count();
        System.out.println("Count > 10: " + count);
    }
}

