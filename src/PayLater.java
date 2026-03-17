public class PayLater implements Payment{
    @Override
    public void pay(int amount) {
        System.out.println("Paid" + amount + "Using Paylater");
    }

}
