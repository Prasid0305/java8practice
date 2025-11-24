package lambda_expression.streamAPI.employeeanalytics;

public class Employee {
     String name;
     String department;
    int salary;
     int age;

    public Employee(String name, String department, int salary, int age) {
        this.name = name;
        this.department = department;
        this.salary = salary;
        this.age = age;
    }

    @Override
    public String toString() {
        return "\n \t\t\t\tname: " + name  + " ( " + department + " " + salary + "rs  " + age +"yrs )";
    }
}
