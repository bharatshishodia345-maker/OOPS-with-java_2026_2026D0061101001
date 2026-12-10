import java.util.PriorityQueue;

class SuportRequest implements Comparable<SuportRequest>{
    int requstID;
    String issue;
    int priority;

    public SuportRequest(int requstID,String issue,int priority){
        this.requstID = requstID;
        this.issue = issue;
        this.priority = priority;
    }

    
    @Override
    public int compareTo(SuportRequest other) {
        // TODO Auto-generated method stub
        return Integer.compare(this.priority, other.priority);
    }

    
    @Override
    public String toString() {
        // TODO Auto-generated method stub
        String type =  (priority == 1) ? "Ceitical" : "Normal";
        return "[ID : " + requstID + "|" + type + "|" + issue + "]";

    }
}



public class CustomerCareCentre {
    public static void main(String[] args) {
        PriorityQueue<SuportRequest> queue = new PriorityQueue<>();

        queue.offer(new SuportRequest(101, "Password Reset", 2));
        queue.offer(new SuportRequest(102, "Profile Update", 2));
        queue.offer(new SuportRequest(103, "Server Down", 1));

        System.out.println("Next request to process(peek) : " + queue.peek());

        System.out.println("\n Request Processing");

        while(!queue.isEmpty()){
            SuportRequest process = queue.poll();
            System.out.println("Processed : " + process);
        }

    }
}
