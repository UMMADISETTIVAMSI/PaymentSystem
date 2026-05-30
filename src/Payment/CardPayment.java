package Payment;

public class CardPayment extends Pay {

    @Override
    public void pay(double amount) {
        System.out.println("Card Payment Successful");
        System.out.println("Amount Paid: " + amount);
    }

}