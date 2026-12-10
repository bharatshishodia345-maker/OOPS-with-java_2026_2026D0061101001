

sealed interface Payment permits CashPayment, CardPayment, UpiPayment {
    void processPayment(double amount);
}

final class CashPayment implements Payment{
    
    @Override
    public void processPayment(double amount) {
        // TODO Auto-generated method stub
        System.out.println("Paid Rs." + amount + "via CashPayment");
    }
}
final class CardPayment implements Payment{
    
    @Override
    public void processPayment(double amount) {
        // TODO Auto-generated method stub
        System.out.println("Paid Rs." + amount + "via CardPayment");
    }
}
final class UpiPayment implements Payment{
    
    @Override
    public void processPayment(double amount) {
        // TODO Auto-generated method stub
        System.out.println("Paid Rs." + amount + "via UpiPayment");
    }
}


public class PaymentGateway {
    public static void main(String[] args) {
        Payment p1 = new CashPayment();
        Payment p2 = new  CardPayment();
        Payment p3 = new UpiPayment();

        p1.processPayment(5000.0);
        p2.processPayment(4000.0);
        p3.processPayment(6500.0);
    }
}
