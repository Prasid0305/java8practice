package lambda_expression.streamAPI.employeeanalytics;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class EmployeeAnalytics {
    public static void main(String[] args){
        List<Employee> emp;
        emp = Arrays.asList(
            new Employee("Prasid","IT",5000,21),
            new Employee("Akash","Finance",4000,32),
            new Employee("Roy","Hr",4000,29),
            new Employee("Ken","Finance",8000,40),
            new Employee("Sid","IT",10000,50)


        );
        List<Employee> itDepartment = emp.stream()
                .filter(e->e.department.contains("IT"))
                .collect(Collectors.toList());
        System.out.println("employees in the It department are: " +itDepartment);

        Employee highestSalary = emp.stream()
                .max(Comparator.comparingInt(e-> e.salary))
                .orElse(null);
        System.out.println("Highest salary is: " +highestSalary);


        Map<String, List<Employee>> departmentGroups = emp.stream()
                .collect(Collectors.groupingBy(e -> e.department ));

        departmentGroups.forEach((dept, employees) -> {
            System.out.println("\nDepartment: " + dept);
            employees.forEach(e -> System.out.println(e));
        });


        double totalSalary = emp.parallelStream()
                .map(e -> e.salary)
                .reduce(0, Integer::sum);

        System.out.println("Total Salary of All Employees: ₹" + totalSalary);


        List<Employee> sortedBySalary = emp.stream()
                .sorted((e1, e2) -> Double.compare(e2.salary, e1.salary))
                .collect(Collectors.toList());

        System.out.println("Sorted by Salary Desc: " + sortedBySalary);
    }

}
