//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
Payment payment = new CreditCardPayment();

PaymentContext context = new PaymentContext(payment);
context.executePayment(100);
System.out.println("I clobe the thorugh git bash here and pushing the code in change v3 branch");

    }
}