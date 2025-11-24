package lambda_expression.personal_assignment;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;
import java.util.function.Predicate;
/**
 * Demonstrates the usage of the {@link Predicate} functional interface
 * to filter a list of integers based on two conditions:
 * <ul>
 *     <li>Numbers that are even</li>
 *     <li>Numbers greater than 50</li>
 * </ul>
 *
 * <p>The program accepts a list of integers from the user, stores them
 * in a collection, and applies stream filtering using Predicate lambdas.</p>
 */
public class PredicateAssignment {
    /**
     * Entry point of the program.
     * Reads a list of integers from the user and filters them
     * using two {@link Predicate} instances.
     *
     * @param args command-line arguments (not used)
     */
    public static void main(String[] args){
        /**
         * Predicate to check if a number is even.
         */

        Predicate<Integer> evenNubers = n->n%2==0;

        /**
         * Predicate to check if a number is greater than 50.
         */
        Predicate<Integer> greaterNumber = n->n>50;

        // List to store user input values
        List<Integer> numbers = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the size :");
        int n = sc.nextInt();
        System.out.println("enter the numbers :\n");
        for(int i =0; i<n ; i++){
            numbers.add(sc.nextInt());

        }

        // Display even numbers
        System.out.println("even numbers form the  list are  ");
        numbers.stream()
                .filter(evenNubers)
                .forEach(System.out::println);

        // Display numbers greater than 50 (distinct values only)
        System.out.println("the numbers greater than 50 are:");
        numbers.stream()
                .distinct()
                .filter(greaterNumber)
                .forEach(System.out::println);

        numbers.stream()
                .distinct()
                .forEach(num -> {
                    if (evenNubers.test(num))
                        System.out.println("\nEven → " + num);
                    if (greaterNumber.test(num))
                        System.out.println("greater than 50 → " + num);
                });

    }

}
