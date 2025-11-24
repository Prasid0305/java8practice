package lambda_expression.employee.sorting.lambda;

/**
 * Represents an employee with a name and age.
 * <p>
 * This class provides a simple model used for demonstrating sorting
 * with lambda expressions in {@link EmployeeSortingLambda}.
 */
public class Employee {
    String name;
    int age;
    /**
     * Constructs an {@code Employee} with the specified name and age.
     *
     * @param name the employee's name
     * @param age  the employee's age
     */
    public Employee(String name, int age) {
        this.name = name;
        this.age = age;
    }
    /**
     * Returns a string representation of the employee object.
     *
     * @return a formatted string containing the employee's name and age
     */
    public String toString() {
        return name + " (" + age + ")";
    }
}
