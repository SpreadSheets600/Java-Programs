
import java.util.Scanner;

class MyException extends Exception {

    MyException(String s) {
        System.out.println(s);
    }
}

public class ExceptionHandling {

    public static void main(String args[]) {
        Scanner scanner = new Scanner(System.in);
        Scanner scanInt = new Scanner(System.in);

        try {
            System.out.print("Enter Your Nationality: ");
            String nation = scanner.nextLine();

            System.out.print("Enter Your Age: ");
            int age = scanInt.nextInt();

            if ((age < 18) || !(nation.equals("Indian"))) {
                MyException e = new MyException("You Are Not Indian Or You Are Not Old Enough");
                throw e;
            }
        } catch (MyException e) {
            System.out.print("To Continue Please Enter Valid Nationality And Age ~");

            System.out.print("Enter Your Nationality: ");
            String nation = scanner.nextLine();

            System.out.print("Enter Your Age: ");
            int age = scanInt.nextInt();
        }
    }
}
