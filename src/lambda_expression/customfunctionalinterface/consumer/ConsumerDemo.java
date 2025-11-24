package lambda_expression.customfunctionalinterface.consumer;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;


/**
 * Demonstrates the use of Java 8 Consumer functional interface.
 *
 * <p>This example shows how to use {@link java.util.function.Consumer}
 * to perform actions on data, how to combine multiple Consumers using
 * the <b>andThen()</b> method, and how to apply them with a List using
 * <b>forEach()</b>.</p>
 *
 * <p><b>Key Concepts:</b></p>
 * <ul>
 *   <li>Consumer<T> – a functional interface that performs an operation on a value.</li>
 *   <li>accept(T t) – the abstract method that executes the action.</li>
 *   <li>andThen() – used to chain two Consumers so both run in sequence.</li>
 *   <li>forEach() – applies a Consumer to each element in a collection.</li>
 * </ul>
 */
public class ConsumerDemo {

    /**
     * Entry point for demonstrating Consumer usage.
     */
    public static void main(String[] args){

        // List of sample employee salaries
        List<Integer> salaries = Arrays.asList(40000, 55000, 70000, 30000);


        // Consumer to categorize employees based on salary
        Consumer<Integer> salaryCategory = sal->{
            if(sal > 50000)
                System.out.println("high earner");
            else
                System.out.println("regular earner");
        };

        // Consumer to print the actual salary
        Consumer<Integer> printSalary = sal -> System.out.println("\nSalary:" +sal);


        // Combine both consumers so that salary is printed first, then category is shown
        Consumer<Integer> combinedConsumer = printSalary.andThen(salaryCategory);


        // Apply combined consumer to each salary in the list
        salaries.forEach(combinedConsumer);

    }
}
