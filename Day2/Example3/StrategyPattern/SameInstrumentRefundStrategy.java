package Day2.Example3.StrategyPattern;

public class SameInstrumentRefundStrategy implements RefundStrategy {
    @Override
    public void doRefund() {
        System.out.println("Refund returned to the original payment method.");
    }
}
