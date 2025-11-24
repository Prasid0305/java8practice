package lambda_expression.mathOperation;
/**
 * Functional interface representing a basic mathematical operation
 * that takes two integer inputs and returns an integer result.
 * <p>
 * This interface is used with lambda expressions to implement
 * different mathematical operations dynamically.
 */
@FunctionalInterface
interface MathOperation {
    int operate(int a, int b);
}
