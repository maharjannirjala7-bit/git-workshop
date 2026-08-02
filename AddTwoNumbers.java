import java.util.Scanner;

public class AddTwoNumbers {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first number: ");
        int num1 = sc.nextInt();

        System.out.print("Enter second number: ");
        int num2 = sc.nextInt();

        int sum = num1 + num2;
        int sub = num1-num2;
        int multiply= num1*num2;
        int divide = num2/num1;

        System.out.println("Sum = " + sum);
        System.out.println("Sub= "+sub);
        System.out.println("Multiplication= "+multiply);
        System.out.println("Division= "+divide);

        sc.close();
    }
}