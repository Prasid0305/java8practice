package lambda_expression.mathOperation;


import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.logging.Logger;



public class simpleOperation {
    public static void main(String [] args){

        Logger logger = Logger.getLogger(LambdaDemo.class.getName());
        Scanner sc = new Scanner(System.in);

        List<Integer> numbers = new ArrayList<>();

        System.out.println("enter the size");
        int n = sc.nextInt();

        System.out.println("enter the numbers:");
        for (int i = 0; i < n; i++) {

            numbers.add(sc.nextInt());
        }

        System.out.println("the numbers are :" +numbers);
        System.out.println("numbers greater than 50:");
        numbers.forEach(num-> {

            if(num>50)
                System.out.println(num);

                }
                );
    }
}
