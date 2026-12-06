package service;

public class PercentageDiscount implements Discount{

    private double percentage;

    public PercentageDiscount(double percentage) {

        if (percentage < 0 || percentage > 100) {
            throw new IllegalArgumentException(
                "Discount must be between 0 and 100.");
        }

        this.percentage = percentage;
    }

    @Override
    public double calculateDiscount(double cartAmount) {

        return cartAmount * percentage / 100;
    }
}

