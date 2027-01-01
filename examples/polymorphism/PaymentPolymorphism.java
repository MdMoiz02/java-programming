interface PaymentMethod {
    String pay(double amount);
}

class CardPayment implements PaymentMethod {
    @Override
    public String pay(double amount) {
        return String.format("Paid $%.2f by card.", amount);
    }
}

class WalletPayment implements PaymentMethod {
    @Override
    public String pay(double amount) {
        return String.format("Paid $%.2f from a digital wallet.", amount);
    }
}

public class PaymentPolymorphism {
    private static void checkout(PaymentMethod method, double amount) {
        System.out.println(method.pay(amount));
    }

    public static void main(String[] args) {
        PaymentMethod card = new CardPayment();
        PaymentMethod wallet = new WalletPayment();

        checkout(card, 24.50);
        checkout(wallet, 13.25);
    }
}
