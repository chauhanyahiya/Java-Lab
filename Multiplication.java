
import java.util.Scanner;

class Multiplication {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int a, b, mul;

        System.out.print("Enter first number: ");
        a = sc.nextInt();

        System.out.print("Enter second number: ");
        b = sc.nextInt();

        mul = a * b;

        System.out.println("Multiplication = " + mul);
    }
}
