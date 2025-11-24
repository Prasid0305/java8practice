package lambda_expression.personal_assignment.customfi;


/**
 * Demonstrates the usage of a custom functional interface {@link StringFormatter}
 * by applying different string transformation operations using lambda expressions.
 *
 * <p>This class performs three formatting actions on a given string:</p>
 * <ul>
 *     <li>Convert the string to uppercase</li>
 *     <li>Reverse the string</li>
 *     <li>Add a greeting prefix to the string</li>
 * </ul>
 *
 * <p>The purpose of this example is to showcase how custom functional interfaces
 * can be used with lambda expressions to create reusable formatting logic.</p>
 *
 * @author YourName
 * @version 1.0
 */
public class CustomFunctionalInterface {

    /**
     * Entry point of the program. Demonstrates the usage of lambda expressions
     * implementing the {@link StringFormatter} interface.
     *
     * @param args command-line arguments (not used)
     */
    public static void main(String[] args){
        String input ="prasid";

        System.out.println("original:" +input);

        /**
         * Lambda expression to convert a string to uppercase.
         */

        StringFormatter toUpperCase = str -> str.toUpperCase();
        System.out.println("upper case:"+toUpperCase.format(input));


        /**
         * Lambda expression to reverse the given string.
         */
        StringFormatter reverse = str -> new StringBuilder(str).reverse().toString();
        System.out.println("reversed:" +reverse.format(input));


        /**
         * Lambda expression to add a greeting prefix.
         */
        StringFormatter prefix = str ->"Hello " +str;
        System.out.println("prefixed: " +prefix.format(input));

    }
}
