
import java.util.Scanner;

public class ScannerDemo {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your name: ");
        String jamal = sc.nextLine();

        System.out.println("Your name is: " + jamal);

        sc.close();
    }
}
