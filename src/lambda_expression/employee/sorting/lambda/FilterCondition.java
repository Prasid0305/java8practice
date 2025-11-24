package lambda_expression.employee.sorting.lambda;

@FunctionalInterface
interface FilterCondition {
    boolean test(Employee e);
}