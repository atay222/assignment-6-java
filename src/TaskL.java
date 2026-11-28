
import java.util.Scanner;

public class TaskL {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter an expression: ");
        String str = sc.nextLine();

        String[] parts = str.trim().split("\\s+");

        double num1 = Double.parseDouble(parts[0]);
        String operator = parts[1];
        double num2 = Double.parseDouble(parts[2]);

        double result = 0;

        if (operator.equals("+")) {
            result = num1 + num2;
        } else if (operator.equals("-")) {
            result = num1 - num2;
        } else if (operator.equals("*")) {
            result = num1 * num2;
        } else if (operator.equals("/")) {
            if (num2 != 0) {
                result = num1 / num2;
            } else {
                System.out.println("Cannot divide by zero");
                sc.close();
                return;
            }
        } else {
            System.out.println("Invalid operator");
            sc.close();
            return;
        }

        if (result == (int) result) {
            System.out.println((int) result);
        } else {
            System.out.println(result);
        }

        sc.close();
    }
}
