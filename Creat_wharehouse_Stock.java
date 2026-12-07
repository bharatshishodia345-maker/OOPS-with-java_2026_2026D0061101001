import java.util.*;



public class Creat_wharehouse_Stock {
    public static void main(String[] args) {
        
        HashMap<String,Integer> stock = new HashMap<>();

        //inserting
        stock.put("A01", 60);
        stock.put("A02", 30);
        stock.put("A03", 50);
        stock.put("A04", 10);
        System.out.println("Total Quintity of Stock");
        System.out.println(stock.values());

        //Upaditing
        stock.put("A01",50);
        System.out.println("Updating A01 value");
        System.out.println(stock);

        //searching
        System.out.println("Searching A01");
        System.out.println("Quintity -> " + stock.get("A01"));

        //Deleting
        stock.remove("A01");
        System.out.println("Removing A01");
        System.out.println(stock);
    }
  
  
}
