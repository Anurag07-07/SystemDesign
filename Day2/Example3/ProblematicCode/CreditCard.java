package Day2.Example3.ProblematicCode;

public abstract class CreditCard {
    private String cardNumber; 
    private String cardHolder; 
    private String expiryDate;
    private int cvv;
    
    //Getter and Setters

    public abstract void Swipepay();
    public abstract void doRefund();
    public abstract void onlinePayment();
    public abstract void tapandPay();
    public abstract void upiPayment();
    public abstract void IntlPayment();
}
