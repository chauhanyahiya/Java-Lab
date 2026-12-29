
import java.util.Scanner;

class Division {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double a, b, div;

        System.out.print("Enter first number: ");
        a = sc.nextDouble();

        System.out.print("Enter second number: ");
        b = sc.nextDouble();

        if (b != 0) {
            div = a / b;
            System.out.println("Division = " + div);
        } else {
            System.out.println("Cannot divide by zero");
        }
    }
}
