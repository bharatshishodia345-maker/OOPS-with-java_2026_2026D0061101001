import java.util.LinkedList;
import java.util.ListIterator;

 public class BrowserHistory{
    public static void vistpages(LinkedList<String> history,String url,int max_Limit){
        if (max_Limit == history.size()) {
            String older = history.removeFirst();
            System.out.println("Your History Is Full remove old History : "+ older);
        }
        history.addLast(url);
    }

    public static void main(String[] args) {
        int max_limit = 3;
        LinkedList<String> history = new LinkedList<>();
        vistpages(history, "Google.com", max_limit);
        vistpages(history, "Facebook.com", max_limit);
        vistpages(history, "Unstop.com", max_limit);
        vistpages(history, "Opera.com", max_limit);

        System.out.println("Current History : " + history);

        ListIterator<String> iterator = history.listIterator();
        System.out.println("\n Moving Forward");
        while(iterator.hasNext()){
            System.out.println("->" + iterator.next());
        }
        System.out.println("\n Moving Backward");
        while(iterator.hasPrevious()){
            System.out.println("->" + iterator.previous());
        }
    }
}
