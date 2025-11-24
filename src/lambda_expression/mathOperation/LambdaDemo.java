package lambda_expression.mathOperation;





import java.util.LinkedHashMap;
import java.util.Map;
import java.util.logging.Logger;

public class LambdaDemo {

    /**
     * The main entry point of the program.
     * <p>
     * Initializes a set of arithmetic operations using lambda expressions,
     * stores them in a {@link LinkedHashMap}, and logs the result of
     * each operation using {@link java.util.logging.Logger}.
     *
     * @param args command-line arguments (not used)
     */
public static void main(String[] args){

    Logger logger = Logger.getLogger(LambdaDemo.class.getName());

    int a = 10, b = 5;
// Define operations using lambda expressions and store in LinkedHashMap
    Map<String, MathOperation> ops = new LinkedHashMap<>();
    ops.put("Add",       (x, y) -> x + y);
    ops.put("Sub",  (x, y) -> x - y);
    ops.put("Multiply",  (x, y) -> x * y);
    ops.put("Div",    (x, y) ->  x / y);

    // single place that executes and prints all results
    ops.forEach((name, op) -> logger.info(name + ": " + op.operate(a, b)));
}
}
