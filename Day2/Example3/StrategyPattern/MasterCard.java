package Day2.Example3.StrategyPattern;

import java.util.Objects;

public class MasterCard extends CreditCard implements RefundCompatibleCreditCard {
    private final RefundStrategy refundStrategy;

    public MasterCard() {
        this(new SameInstrumentRefundStrategy());
    }

    public MasterCard(RefundStrategy refundStrategy) {
        this.refundStrategy = Objects.requireNonNull(refundStrategy, "refundStrategy");
    }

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
        refundStrategy.doRefund();
    }
}
