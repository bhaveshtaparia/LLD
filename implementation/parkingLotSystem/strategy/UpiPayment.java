package strategy;

public class UpiPayment implements PaymentStrategy {
    public void pay(double fee){
        System.out.println("paying money from UPI -- "+ fee);
    }
}
