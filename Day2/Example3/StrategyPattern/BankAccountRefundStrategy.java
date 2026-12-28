package Day2.Example3.StrategyPattern;

public class BankAccountRefundStrategy implements RefundStrategy {
    @Override
    public void doRefund() {
        System.out.println("Refund sent to the cardholder's bank account.");
    }
}
