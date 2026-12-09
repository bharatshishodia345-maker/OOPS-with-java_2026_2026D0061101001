class InvalidAmountException extends Exception{
    public InvalidAmountException(String message){
        super(message);
    }
}

class BankAccount{
    private double blance = 1500.0;

    public void deposit(double amount) throws InvalidAmountException{
        if(amount <= 0 ){
            throw new InvalidAmountException("Please Enter Valid Amount this is Invalid Amount!...");
        }
        blance += amount;
        System.out.println("Successfully deposited Rs."+ amount + "New Balance: Rs. " + blance);
    }
}

public class Deposite_amount {
    public static void main(String[] args) {
        BankAccount account = new BankAccount();

        try{
            System.out.println("Attemting the Amout you enter");
            account.deposit(-500);
        }
        catch (InvalidAmountException e){
            System.out.println("Invalid amount" + e.getMessage());
        }
        finally{
                System.out.println("Transation Seccussfully End : Thank you of using Our Bank service ");
        }
    }
}
