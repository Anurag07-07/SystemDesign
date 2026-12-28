package Day2.Example3.StrategyPattern;

import java.util.Objects;

public class VisaCreditCard extends CreditCard implements RefundCompatibleCreditCard {
    private final RefundStrategy refundStrategy;

    public VisaCreditCard() {
        this(new BankAccountRefundStrategy());
    }

    public VisaCreditCard(RefundStrategy refundStrategy) {
        this.refundStrategy = Objects.requireNonNull(refundStrategy, "refundStrategy");
    }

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
        this.refundStrategy.doRefund();
    }
}
