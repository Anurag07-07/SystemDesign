package Day2.Example3.BetterCode;

public class RupayCreditCard extends CreditCard implements UpiCompatibleCreditCard , RefundCompatableCreditCard {
    @Override
    public void Swipepay() {
        System.out.println("RuPay swipe payment completed.");
    }

    @Override
    public void onlinePayment() {
        System.out.println("RuPay online payment completed.");
    }

    @Override
    public void tapandPay() {
        System.out.println("RuPay tap-and-pay payment completed.");
    }

    @Override
    public void upiPayment() {
        System.out.println("RuPay UPI payment processed successfully.");
    }

    @Override
    public void doRefund() {
        System.out.println("RuPay refund completed.");
    }
}
