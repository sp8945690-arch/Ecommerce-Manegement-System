package payment;
import java.util.*;
public class CashPayment implements Payment{

    @Override
    public boolean makePayment(double amount, Scanner scanner) {

        System.out.println("Cash on Delivery selected.");
        System.out.println(
            "Amount Rs." + amount + " will be collected on delivery.");

        return true;
    }
}


