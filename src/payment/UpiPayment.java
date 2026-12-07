package payment;
import java.util.Scanner;
public class UpiPayment implements Payment{

    @Override
    public boolean makePayment(double amount, Scanner scanner) {

        System.out.print("Enter UPI ID: ");
        String upiId = scanner.nextLine().trim();

        if (upiId.isEmpty() || !upiId.contains("@")) {
            System.out.println("Invalid UPI ID.");
            return false;
        }

        System.out.println("UPI payment successful!");
        System.out.println("Amount paid: Rs." + amount);

        return true;
    }
}
