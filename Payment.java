package payment;
import java.util.Scanner;
public interface Payment {
    boolean makePayment(double amount, Scanner scanner);
}
