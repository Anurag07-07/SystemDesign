package Day2.Example3.ProblematicCode;

public class DinersCreditCard extends CreditCard {
    private String cardNumber; 
    private String cardHolder; 
    private String expiryDate;
    private int cvv;
    
    //Getter and Setters

    @Override
    public void Swipepay() {
        System.out.println("Visa swipe payment completed.");
    }

    @Override
    public void doRefund() {
        System.out.println("Visa refund completed.");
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
    public void upiPayment() {
        System.out.println("Visa UPI payment completed.");
    }

    @Override
    public void IntlPayment() {
        System.out.println("Diners international payment completed.");
    }
}
