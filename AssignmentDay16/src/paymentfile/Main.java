package paymentfile;

public class Main {
    public static void main(String[] args) {

        PaymentProcessor.processFile();
        System.out.println("\nValid Payments: "+PaymentProcessor.payments.size());
        System.out.println("Failed Payments: "+PaymentProcessor.errors.size());
        System.out.println("\nValid Payment Details:");

        for(Payment p:PaymentProcessor.payments) {
            System.out.println(p);
        }
    }
}
