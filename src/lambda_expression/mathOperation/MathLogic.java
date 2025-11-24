package lambda_expression.mathOperation;
/**
 * A functional interface that defines a single abstract method
 * for performing mathematical operations on two integers.
 * <p>
 * This interface can be implemented using lambda expressions to define
 * various operations such as addition, subtraction, multiplication, etc.
 *
 * <pre>
 * Example:
 * MathLogicInterface add = (a, b) -> a + b;
 * int result = add.operateMathLogic(5, 3); // returns 8
 * </pre>
 */

@FunctionalInterface
interface MathLogicInterface{
    /**
     * Performs a mathematical operation on two integers.
     *
     * @param a the first operand
     * @param b the second operand
     * @return the result of applying the operation
     */
    int operateMathLogic(int a, int b);
}

/**
 * Demonstrates the use of Java 8 lambda expressions with a functional interface.
 * <p>
 * This class defines two lambda-based implementations of {@link MathLogicInterface}:
 * one for addition and another for subtraction.
 */
public class MathLogic {

    /**
     * The entry point of the program.
     * <p>
     * It demonstrates how to use lambda expressions to implement simple
     * mathematical operations like addition and subtraction.
     *
     * @param args command-line arguments (not used)
     */
    public static void main(String[] args){
        MathLogicInterface add =(a,b)-> a+b;
        MathLogicInterface sub =(a,b)-> a-b;

        System.out.println("add:" +add.operateMathLogic(12,10));
        System.out.println("sub:" +sub.operateMathLogic(12,10));
    }
}
