class TicketBooking extends Thread{
    @Override 
    public void run(){
        try{
            System.out.println("Ticket Booking Start.......😁");
            Thread.sleep(1000);
            System.out.println("Tecket Booked SuccessFully.....❤️😊");
        }catch(InterruptedException e){
            System.out.println("InterruptedExcaption 😒 "+ e);
        }
    }
}

class Notification extends Thread{
    @Override 
    public void run(){
        System.out.println("Notification : your Ticket Booked Successfully 👍");
    }
}


public class multy_threading_railways {
    public static void main(String[] args) {
        TicketBooking t1 = new TicketBooking();
        Notification t2 = new Notification();

        t1.setPriority(Thread.MAX_PRIORITY);
        t2.setPriority(Thread.NORM_PRIORITY);
        t1.start();

        try{
            t1.join();
        }catch(InterruptedException e){
            System.out.println(e);
        }
        t2.start();
    }
}
