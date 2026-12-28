package Day2.Example3.BetterCode;

public class MasterCard extends CreditCard implements RefundCompatableCreditCard {
    @Override
    public void Swipepay() {
        System.out.println("Mastercard swipe payment completed.");
    }

    @Override
    public void onlinePayment() {
        System.out.println("Mastercard online payment completed.");
    }

    @Override
    public void tapandPay() {
        System.out.println("Mastercard tap-and-pay payment completed.");
    }

    @Override
    public void doRefund() {
        System.out.println("Mastercard refund completed.");
    }
}
