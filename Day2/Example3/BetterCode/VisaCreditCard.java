package Day2.Example3.BetterCode;

public class VisaCreditCard extends CreditCard implements RefundCompatableCreditCard {
    @Override
    public void Swipepay() {
        System.out.println("Visa swipe payment completed.");
    }

    @Override
    public void onlinePayment() {
        System.out.println("Visa online payment completed.");
    }

    @Override
    public void tapandPay() {
        System.out.println("Visa tap-and-pay payment completed.");
    }

    @Override
    public void doRefund() {
        System.out.println("Visa refund completed.");
    }
}
