package lambda_expression.customfunctionalinterface.supplier;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.List;
import java.util.function.Supplier;


/**
 * Demonstrates the use of Java 8 Supplier functional interface.
 *
 * <p>This example shows how to use {@link java.util.function.Supplier}
 * to provide values on demand. A Supplier does not take any input but
 * returns a value when its {@code get()} method is called.</p>
 *
 * <p><b>Key Concepts:</b></p>
 * <ul>
 *   <li>Supplier<T> – functional interface that supplies a value (no input parameters).</li>
 *   <li>get() – the abstract method that returns the supplied value.</li>
 *   <li>Often used for lazy evaluation or to generate random or computed values.</li>
 * </ul>
 */
public class SupplierDemo {

    /**
     * Entry point for demonstrating Supplier usage.
     */
    public static void main(String [] args){

        // List of names to choose from
        List<String> names = Arrays.asList("Prasid", "Gowda", "Sid", "Ram","Pedri");

        // Supplier that returns a random name from the list each time it's called
        Supplier<String> randomName = () -> {
            int index = (int) (Math.random() * names.size());
            return names.get(index);
        };

        // Print a randomly selected name
        System.out.println(randomName.get());



    }


}
