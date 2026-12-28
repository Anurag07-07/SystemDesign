package Day2.Example3.StrategyPattern;

public class DinersCreditCard extends CreditCard {
    @Override
    public void Swipepay() {
        System.out.println("Diners Club swipe payment completed.");
    }

    @Override
    public void onlinePayment() {
        System.out.println("Diners Club online payment completed.");
    }

    @Override
    public void tapandPay() {
        System.out.println("Diners Club tap-and-pay payment completed.");
    }
}
