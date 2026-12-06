import java.util.*;

class Book implements Comparable<Book> {
    int id;
    String title;
    int pages;

    Book(int i, String t, int p) {
        id = i;
        title = t;
        pages = p;
    }

    @Override
    public int compareTo(Book o) {
        return this.pages - o.pages;
    }

    @Override
    public String toString() {
        return id + " " + title + " " + pages;
    }
}

public class Sorting {
    public static void main(String[] args) {

        ArrayList<Book> books = new ArrayList<>();

        books.add(new Book(101, "Java Basics", 150));
        books.add(new Book(104, "Data Structures", 150));
        books.add(new Book(103, "Computer Networks", 250));
        books.add(new Book(102, "Operating Systems", 400));

        books.sort(null);

        System.out.println(books);
    }
}