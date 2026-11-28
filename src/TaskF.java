
import java.util.Scanner;

public class TaskF {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String str = sc.nextLine();

        String result = str.replaceAll("[0-9]", "");

        System.out.println(result);

        sc.close();
    }
}
