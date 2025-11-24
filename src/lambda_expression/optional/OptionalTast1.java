package lambda_expression.optional;

import java.util.Optional;


/**
 * Demonstrates the usage of the {@link Optional} class along with
 * functional methods such as {@code map()}, {@code filter()}, and
 * {@code orElse()} to safely process string values.
 *
 * <p>This example starts with an Optional containing a string,
 * performs trimming and uppercase conversion, validates its length,
 * and finally returns a processed value or a default fallback.</p>
 *
 * <p>The intention is to show how Optional can be used to avoid
 * null-checking while applying a transformation pipeline.</p>
 */
public class OptionalTast1 {

    /**
     * Entry point of the program.
     * Processes a string inside {@link Optional} using functional operations
     * and prints the final result after validation.
     *
     * @param args command-line arguments (not used)
     */
    public static void main(String[] args){

        /**
         * Optional containing string input with leading/trailing spaces.
         */
        Optional<String> name = Optional.of("       java developer   ");

        // Remove extra spaces
        String result = name.map(str -> str.trim())
                // Convert to uppercase
                .map(str->str.toUpperCase())
                // Validate length
                .filter(str->str.length()>5)
                // Default fallback
                .orElse("Invalid");
        System.out.println(result);
    }
}
