package lambda_expression.customfunctionalinterface.function;

import java.util.function.BiFunction;
import java.util.function.Function;


/**
 * Demonstrates the use of Java 8 Function functional interface.
 *
 * <p>This example shows how to use {@link java.util.function.Function}
 * to transform input data into a result, and how to chain multiple
 * functions together using the <b>andThen()</b> method.</p>
 *
 * <p><b>Key Concepts:</b></p>
 * <ul>
 *   <li>Function<T, R> – functional interface that takes an input of type T and returns a result of type R.</li>
 *   <li>apply(T t) – method used to execute the function and get the result.</li>
 *   <li>andThen() – combines two functions; the result of the first is passed to the second.</li>
 *   <li>Used for transformations, mappings, or converting data types.</li>
 * </ul>
 */
public class FunctionDemo {

    /**
     * Entry point for demonstrating Function usage.
     */
    public static void main(String[] args){

        // Function to find the length of a given string
        Function<String , Integer> findLength = str->str.length();


        // Function to convert length into a readable message
        Function<Integer, String> toMessage = len -> "Length is: " + len;

        // Chain both functions: first find length, then convert it into message
        Function<String, String> resultFunction = findLength.andThen(toMessage);


        // Apply the combined function to a string input
        String result = resultFunction.apply("PrasidGowda");
        System.out.println(result);

        Function<Integer, Integer> cubicNum = n-> n*n*n;
        System.out.println("cubic number is:" +cubicNum.apply(3));



        //BiFunction
        BiFunction<Integer, Integer, Integer> multiply = (a,b)->a*b;
        int res1 = multiply.apply(5,15);
        System.out.println("BiFunctional operation result: "+res1);
    }
}
