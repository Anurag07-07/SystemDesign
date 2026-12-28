package Day2.Example3.StrategyPattern;

import java.util.Objects;

public class AmexCreditCard extends CreditCard implements RefundCompatibleCreditCard {
    private final RefundStrategy refundStrategy;

    public AmexCreditCard() {
        this(new SameInstrumentRefundStrategy());
    }

    public AmexCreditCard(RefundStrategy refundStrategy) {
        this.refundStrategy = Objects.requireNonNull(refundStrategy, "refundStrategy");
    }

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
        refundStrategy.doRefund();
    }
}
