import java.time.LocalDate;
import java.util.*;

public class Payment
{
    private double amount;
    private String paymentMethod;
    
    public Payment(double amt, String pm){
        this.amount = amt;
        this.paymentMethod = pm;
    }
    
    public double getAmount() { return amount; }
    public String getPaymentMethod() { return paymentMethod; }

    public void setAmount(double amt) { this.amount = amt; }
    public void setPaymentMethod(String pm) { this.paymentMethod = pm; }

    public static String choosePaymentMethod() {
        Scanner sc = new Scanner(System.in);
        System.out.println("\n──────────────────────────────────");
        System.out.println("                   💳 PAYMENT METHOD 💳                  ");
        System.out.println("──────────────────────────────────");
        System.out.println("\t\t [1] Online Banking ");
        System.out.println("\t\t [2] Credit/Debit Card ");
        System.out.println("\t\t [3] e-Wallet ");
        System.out.println("──────────────────────────────────");

        while (true) {
            System.out.print("\nHow would you like to pay? [ 1 | 2 | 3 ] : ");
            String choice = sc.nextLine();

            switch (choice) {
                case "1": return "Online Banking";
                case "2": return "Credit/Debit Card";
                case "3": return "e-Wallet";
                default: System.out.println("Sorry..We don't accept this method! Try again!");
            }
        }
    }
}