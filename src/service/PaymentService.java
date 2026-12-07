package service;
import payment.Payment;
import payment.UpiPayment;
import payment.CardPayment;
import payment.CashPayment;

import java.util.Scanner;

public class PaymentService {

    public boolean processPayment(int choice,
                                  double amount,
                                  Scanner scanner) {

        Payment payment;

        switch (choice) {

            case 1:
                payment = new UpiPayment();
                break;

            case 2:
                payment = new CardPayment();
                break;

            case 3:
                payment = new CashPayment();
                break;

            default:
                System.out.println("Invalid payment choice.");
                return false;
        }

        // Corrected line
        return payment.makePayment(amount, scanner);
    }

    public String getPaymentMethod(int choice) {

        switch (choice) {

            case 1:
                return "UPI";

            case 2:
                return "CARD";

            case 3:
                return "CASH ON DELIVERY";

            default:
                return "UNKNOWN";
        }
    }
}
