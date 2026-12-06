package payment;
import java.util.Scanner;
public class CardPayment implements Payment {

    @Override
    public boolean makePayment(double amount, Scanner scanner) {

        System.out.print("Enter card number: ");
        String cardNumber = scanner.nextLine().trim();

        if (!cardNumber.matches("\\d{16}")) {
            System.out.println("Invalid card number.");
            return false;
        }

        System.out.println("Card payment successful!");
        System.out.println("Amount paid: Rs." + amount);

        return true;
    }
}

