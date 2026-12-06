import java.util.*;

class Product implements Comparable<Product> {

    int product_ID;
    String name;
    int price;

    Product(String n, int r, int m) {
        name = n;
        product_ID = r;
        price = m;
    }

    @Override
    public int compareTo(Product o) {

        
        if (this.price != o.price) {
            return this.price - o.price;
        }

        // Second priority: name
        return this.name.compareTo(o.name);
    }

    @Override
    public String toString() {
        return name + " " + price;
    }
}

class CustomComparator implements Comparator<Product> {

    @Override
    public int compare(Product o1, Product o2) {

        // First priority: price descending
        if (o1.price != o2.price) {
            return o2.price - o1.price;
        }

        // Second priority: name ascending
        return o1.name.compareTo(o2.name);
    }
}

public class Sorting2 {

    public static void main(String[] args) {

        ArrayList<Product> st = new ArrayList<>();

        st.add(new Product("Tv", 1, 150));
        st.add(new Product("lapto", 2, 1500));
        st.add(new Product("moon", 1, 170));

        // Comparable -> price ascending, then name
        st.sort(null);
        System.out.println(st);

        // Comparator -> price descending, then name
        st.sort(new CustomComparator());
        System.out.println(st);
    }
}