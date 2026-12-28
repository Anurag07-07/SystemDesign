package Day2.Example3.StrategyPattern;

import java.util.Objects;

public class RupayCreditCard extends CreditCard implements UpiCompatibleCreditCard, RefundCompatibleCreditCard {
    private final RefundStrategy refundStrategy;

    public RupayCreditCard() {
        this(new SameInstrumentRefundStrategy());
    }

    public RupayCreditCard(RefundStrategy refundStrategy) {
        this.refundStrategy = Objects.requireNonNull(refundStrategy, "refundStrategy");
    }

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
        this.refundStrategy.doRefund();
    }
}
