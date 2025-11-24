package lambda_expression.optional;
import java.util.Optional;
/**
 * Represents a simple User model that stores an email address.
 * Provides an accessor that returns the email wrapped inside {@link Optional}
 * to encourage safe handling of potentially null values.
 */
class User {
    private String email;

    User(String email) {
        this.email = email;
    }


    /**
     * Returns the email wrapped in an {@link Optional}.
     * This ensures the caller handles the possibility of absence of a value,
     * avoiding {@code NullPointerException}.
     *
     * @return an Optional containing email if present, otherwise Optional.empty()
     */
    Optional<String> getEmail() {
        return Optional.ofNullable(email);
    }
}

/**
 * Demonstrates safe extraction of nested optional values using
 * {@link Optional#flatMap(java.util.function.Function)},
 * {@link Optional#filter(java.util.function.Predicate)}, and
 * {@link Optional#orElse(Object)}.
 *
 * <p>This example covers three scenarios:
 * <ul>
 *     <li>User exists and contains valid email</li>
 *     <li>User exists but contains null or invalid email</li>
 *     <li>User does not exist</li>
 * </ul>
 *
 * The outcome always safely returns a final string message without risk of a null access.
 */
public class OptionalTask2 {


    /**
     * Returns an Optional containing a User object.
     * This method simulates a real-world data fetch scenario, where
     * the resulting value may or may not be available.
     *
     * <p>Try toggling different return statements to simulate various conditions.</p>
     *
     * @return an Optional containing a User, or Optional.empty()
     */
    static Optional<User> getUser() {
         //return Optional.of(new User("prasid@example.com"));
         return Optional.of(new User(null));
//        return Optional.empty();
    }


    /**
     * Entry point of the program. Fetches user details using Optional
     * and processes nested possible null values safely.
     *
     * @param args command-line arguments (not used)
     */
    public static void main(String[] args) {

        Optional<User> user = getUser();

        // Safely extract email using Optional chaining
        String email = user
                .flatMap(User::getEmail)
                .filter(e -> e.contains("@"))
                .orElse("Email Not Found");

        System.out.println(email);
    }
}

