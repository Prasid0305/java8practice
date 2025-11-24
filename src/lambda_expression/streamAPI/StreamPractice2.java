package lambda_expression.streamAPI;

import java.util.*;
import java.util.stream.*;

public class StreamPractice2 {
    public static void main(String[] args) {

        List<Integer> numbers = IntStream.rangeClosed(1, 1_000_000)
                .boxed()
                .collect(Collectors.toList());

        long start, end;

        // Sequential
        start = System.currentTimeMillis();
        long seqSum = numbers.stream()
                .map(n -> n * n)
                .mapToLong(n -> n)
                .sum();
        end = System.currentTimeMillis();
        System.out.println("Sequential Time: " + (end - start) + " ms");

        // Parallel
        start = System.currentTimeMillis();
        long parallelSum = numbers.parallelStream()
                .map(n -> n * n)
                .mapToLong(n -> n)
                .sum();
        end = System.currentTimeMillis();
        System.out.println("Parallel Time: " + (end - start) + " ms");

        System.out.println("Sequential Sum: " + seqSum);
        System.out.println("Parallel Sum: " + parallelSum);
    }
}

