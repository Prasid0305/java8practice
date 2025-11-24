package lambda_expression.personal_assignment;

import lambda_expression.customfunctionalinterface.function.FunctionDemo;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.function.Function;

/**
 * Demonstrates the usage of the {@link Function} functional interface
 * to transform strings in different ways using lambda expressions.
 *
 * <p>This program performs three main operations:
 * <ul>
 *   <li>Convert each word in a list to uppercase</li>
 *   <li>Find the length of each word</li>
 *   <li>Create a message for each word containing its length</li>
 * </ul>
 *
 * <p>The example showcases how Function chaining using
 * {@code andThen()} works along with stream mapping.</p>
 *
 * @author YourName
 * @version 1.0
 */
public class FunctionAssignment {

    /**
     * Entry point of the program.
     * Demonstrates usage of Function lambdas and stream operations.
     *
     * @param args command-line arguments (not used)
     */
    public static void main(String[] args ){

        /**
         * Converts a string to uppercase.
         * {@link Function} from String -> String.
         */
        Function<String, String> upperCaseConverter = n->n.toUpperCase();

        /**
         * Finds the length of a given string.
         * {@link Function} from String -> Integer.
         */

        Function<String , Integer> findLength = str->str.length();

        /**
         * Converts an integer length to a formatted text message.
         * {@link Function} from Integer -> String.
         */

        Function<Integer, String> toMessage = len -> "Length is: " + len;

        /**
         * Function chaining example – takes a String, converts it into its length,
         * then into a message. Equivalent to toMessage(findLength(str)).
         */

        Function<String, String> resultFunction = findLength.andThen(toMessage);

// Convert words to uppercase using map()
        List<String> words = Arrays.asList("prasid", "Pluribus", "BaRcalona", "rational");

        // Find the length of each word
        List<String> result1 = words.stream()
                .map(upperCaseConverter)
                .toList();
        System.out.println("Uppercase words: " + result1);

        List<Integer> lengths = words.stream()
                .map(findLength)
                .toList();

        System.out.println("Lengths: " + lengths);

        List<String> combined = words.stream()
                .map(word -> word + " => " + upperCaseConverter.apply(word)
                        + " | " + findLength.apply(word))
                .toList();

        combined.forEach(System.out::println);

    }
}
