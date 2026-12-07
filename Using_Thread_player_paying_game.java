class Player implements Runnable{
    public void run(){
        System.out.println("Player is Playing" + Thread.currentThread().getName());
    }
}

public class Using_Thread_player_paying_game{
    public static void main(String[] args) {
        
        Player p = new Player();

        Thread t1 = new Thread(p,"Player 1");
        Thread t2 = new Thread(p,"Player 2");

        t1.start();
        t2.start();
    }




}