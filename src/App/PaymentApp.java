package App;
import java.util.Scanner;
import Payment.Pay;
import Payment.UpiPayment;
import Payment.CardPayment;
import Payment.NetBankingPayment;

public class PaymentApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("******** PAYMENT SYSTEM ********");
        System.out.println("1. UPI Payment");
        System.out.println("2. Card Payment");
        System.out.println("3. Net Banking Payment");
        System.out.println("4. Exit");
        System.out.print("Enter Choice: ");
        int choice = sc.nextInt();

        if (choice == 4) {
            System.out.println("Thank You!");
            return;
        }

        System.out.print("Enter Amount: ");
        double amount = sc.nextDouble();

        Pay payment = null;

        switch (choice) {

        case 1:
            payment = new UpiPayment();
            break;

        case 2:
            payment = new CardPayment();
            break;

        case 3:
            payment = new NetBankingPayment();
            break;

        default:
            System.out.println("Invalid Choice!");
            sc.close();
            return;
        }

        payment.pay(amount);
    }
}