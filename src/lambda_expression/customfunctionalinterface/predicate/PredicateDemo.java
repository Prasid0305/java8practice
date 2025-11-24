package lambda_expression.customfunctionalinterface.predicate;

import java.util.Arrays;
import java.util.List;
import java.util.function.BiPredicate;
import java.util.function.Predicate;
/**
 * Demonstrates the use of Java 8 Predicate functional interface.
 *
 * <p>This example shows how to use Predicate with simple conditions,
 * how to combine predicates using <b>and()</b> and <b>or()</b> methods,
 * and how to apply them with Streams.</p>
 *
 * <p><b>Key Concepts:</b></p>
 * <ul>
 *   <li>Predicate<T> – a built-in functional interface that tests a condition and returns true/false.</li>
 *   <li>test(T t) – method used to evaluate the condition.</li>
 *   <li>and(), or() – methods to combine multiple conditions.</li>
 *   <li>Stream + filter() – used to process collections using predicates.</li>
 * </ul>
 */
public class PredicateDemo {
    public static void main(String[] args){

        // Predicate to check if a number is even
        Predicate<Integer> isEven = n->n%2 ==0;

        boolean r1 = isEven.test(8);
        System.out.println(r1);


        // Predicate to check if a number is positive
        Predicate<Integer> isPositive = n-> n>0;

        boolean r2 = isPositive.test(-8);
        System.out.println(r2);


        // Combine both predicates using 'and' (both must be true)
        Predicate<Integer> isEvenAndIsPositive = isEven.and(isPositive);

        boolean r3 = isEvenAndIsPositive.test(20);
        boolean r4 = isEvenAndIsPositive.test(-20);
        System.out.println("AND result for 20:" +r3 +"\nAND result for -20: "+r4);


        // Combine both predicates using 'or' (at least one must be true)
        Predicate<Integer> isEvenOrIsPositive = isEven.or(isPositive);
        boolean r5 = isEvenOrIsPositive.test(5);
        System.out.println("\nOR Result for 5 "+r5);

//Stream IS Pending

        // Using stream to print even numbers only
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6);
        numbers.stream()
                .filter(isEven)
                .forEach(System.out::println);


        //BIPREDICATE
        BiPredicate<String, String> loginCheck = (user, pass) ->
                user.equals("admin") && pass.equals("1234");

        System.out.println(loginCheck.test("admin", "1234"));
    }
}

