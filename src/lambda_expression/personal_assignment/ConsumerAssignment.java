package lambda_expression.personal_assignment;

import java.security.PublicKey;
import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;
/**
 * Demonstrates the usage of the {@link Consumer} functional interface
 * to perform an action on each element of a list.
 *
 * <p>This example creates a list of names and uses a Consumer
 * lambda expression to print a greeting message for each name.</p>
 *
 * <p>Functional Interface Used:
 * {@code Consumer<T>} - accepts a single input and returns no result.</p>
 */
public class ConsumerAssignment {
    /**
     * The entry point of the program.
     * Creates a list of names and uses a Consumer to greet each name.
     *
     * @param args command line arguments (not used)
     */
    public static void main(String[] args){

        List<String> names = Arrays.asList("Prasid", "Gowda", "Pedri");

        /**
         * Consumer lambda that prints a greeting message.
         * Accepts a name and prints "Hello <name>".
         */
        Consumer<String> greet = g->System.out.println("Hello "+g);

        // Applying the consumer to each element using forEach
        names.forEach(greet);
    }
}
