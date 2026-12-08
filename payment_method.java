interface Payment{
    void make_payment(double amount);
}

class UpiPayment implements Payment{
    @Override 
    public void make_payment(double amount){
        System.out.println("Paid Rs." + amount + "via UPI payment");
    }
}

class DebitCard implements Payment{
    @Override 
    public void make_payment(double amount){
        System.out.println("Paid Rs."+ amount + "via DebitCard Payment");
    }
}

public class payment_method {
public static void main(String[] args) {
    Payment p1 = new UpiPayment();
    p1.make_payment(500.00);

    Payment p2 = new DebitCard();
    p2.make_payment(600.00);
}
    
}
