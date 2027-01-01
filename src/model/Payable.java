package model;

public interface Payable {
    double calculateFee();

    static boolean isValidPayment(double amount) {
        return amount >= 0;
    }
}
