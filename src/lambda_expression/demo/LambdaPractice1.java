package lambda_expression.demo;

/**
 * A functional interface representing an operation that takes a name
 * and performs a greeting action.
 * <p>
 * This interface is designed for use with lambda expressions or method
 * references that handle string-based greeting logic.
 *
 * <pre>
 * Example:
 * HelloOperation greet = name -> System.out.println("Hello, " + name + "!");
 * greet.helloName("Prasid");  // Output: Hello, Prasid!
 * </pre>
 */
@FunctionalInterface
interface HelloOperation{

    /**
     * Performs a greeting or action using the given name.
     *
     * @param name the name of the person to greet
     */
    void helloName(String name);
}


/**
 * Demonstrates the use of a Java 8 lambda expression to implement
 * the {@link HelloOperation} functional interface.
 * <p>
 * The lambda expression provides a concise implementation of the
 * {@code helloName} method that prints a personalized greeting.
 */
public class LambdaPractice1 {

    /**
     * The entry point of the program.
     * <p>
     * Creates a lambda expression for the {@link HelloOperation} interface
     * and invokes it to print a greeting message.
     *
     * @param args command-line arguments (not used)
     */
    public static void main(String[] args){
        HelloOperation helloOperation = (name) -> System.out.println("hello!!" +name);

        helloOperation.helloName("prasid");
    }
}
