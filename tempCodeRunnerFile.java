
import java.util.Scanner;

 class Scanner {
     static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your name: ");
        String yahiya = sc.nextLine();

        System.out.println("Your name is: " + yahiya);

        sc.close();
    }
}
