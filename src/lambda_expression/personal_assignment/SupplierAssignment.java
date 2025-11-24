package lambda_expression.personal_assignment;

import java.util.function.Supplier;


/**
 * Demonstrates the usage of the {@link Supplier} functional interface
 * to generate random integer values within a specified range.
 *
 * <p>This example uses {@code Supplier<Integer>} to produce
 * random numbers between 1 and 100 (inclusive) each time
 * the {@code get()} method is invoked.</p>
 */
public class SupplierAssignment {

    /**
     * Entry point of the program.
     * Calls the Supplier five times and prints the randomly generated values.
     *
     * @param args command-line arguments (not used)
     */
    public static void main(String[] args){

        /**
         * Supplier that generates a random integer between 1 and 100.
         * <p>Uses {@code Math.random()} which returns a value between 0.0 and 1.0,
         * then scales it to the desired range.</p>
         */
        Supplier<Integer> randomValue = () ->(int) (Math.random()* 99 + 1);

        // Generate and print five random numbers using the Supplier
        for(int i=1; i<=5; i++) {
            System.out.println( randomValue.get());
        }
    }
}
