package Day2.Example3.BetterCode;

public class AmexCreditCard extends CreditCard implements RefundCompatableCreditCard {
    @Override
    public void Swipepay() {
        System.out.println("American Express swipe payment completed.");
    }

    @Override
    public void onlinePayment() {
        System.out.println("American Express online payment completed.");
    }

    @Override
    public void tapandPay() {
        System.out.println("American Express tap-and-pay payment completed.");
    }

    @Override
    public void doRefund() {
        System.out.println("American Express refund completed.");
    }
}
