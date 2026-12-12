
import java.util.Scanner;
import java.util.InputMismatchException;

public class Inputmismatch {

    public static void main(String args[]) {

        int a, b;
        Scanner sc = new Scanner(System.in);

        while (true) {
            try {
                System.out.println("Enter the number of a and b:");

                a = sc.nextInt();
                b = sc.nextInt();

                System.out.println("Addition = " + (a + b));

                break;
            }
            catch (InputMismatchException e) {

                System.out.println("Please enter valid integer numbers!");

                sc.nextLine();
            }
        }

        sc.close();
    }
}
