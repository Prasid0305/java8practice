package lambda_expression.employee.sorting.lambda;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

import static java.util.Objects.compare;

/**
 * Demonstrates the use of Java 8 lambda expressions to sort a list of {@link Employee} objects.
 * <p>
 * This class performs sorting based on two different properties:
 * <ul>
 *   <li>Employee age — in ascending order</li>
 *   <li>Employee name — in lexicographical (alphabetical) order</li>
 * </ul>
 * <p>
 * The example uses the {@code List.sort()} method with inline lambda expressions,
 * eliminating the need for external comparator classes.
 * <p><b>Concepts demonstrated:</b> Lambda expressions, functional interfaces,
 * custom object sorting, {@link java.util.List}, and {@link java.util.Comparator}.
 */



public class EmployeeSortingLambda {
    /**
     * The entry point of the program.
     * <p>
     * Creates a list of {@link Employee} objects, prints them,
     * sorts them by age and then by name using lambda expressions,
     * and prints the sorted lists.
     *
     * @param args command-line arguments (not used)
     */
    public static void main(String[] args){
        List<Employee> employees = new ArrayList<>();
        employees.add(new Employee("prasid",21));
        employees.add(new Employee("akash",17));
        employees.add(new Employee("sid",88));
        employees.add(new Employee("roy",45));

        System.out.println("print the employees:\n"+employees);
        //Sort employees by age (ascending)
        employees.sort((e1, e2) -> e2.age-(e1.age));


        System.out.println("\nafter sorting the age in ascending order\n"+employees);

        //Sort employees by name (alphabetical)

        employees.sort((e1, e2) -> e1.name.compareTo(e2.name));


        System.out.println("\nsorted in names:\n"+employees);

        System.out.println("\nEmployees aged above 25:");
        filterEmployees(employees, e -> e.age > 25);
    }

    static void filterEmployees(List<Employee> employees, FilterCondition filterCondition) {
        for (Employee e : employees) {
            if (filterCondition.test(e)) {
                System.out.println(e);
            }
        }
    }
}
