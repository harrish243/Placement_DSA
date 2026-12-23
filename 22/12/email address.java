
import java.util.Scanner;

public class EmailValidation {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter email address: ");
        String email = sc.nextLine();

        String pattern =
            "^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$";

        if (email.matches(pattern)) {
            System.out.println("Valid email address");
        } else {
            System.out.println("Invalid email address");
        }

        sc.close();
    }
}
