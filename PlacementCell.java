import java.util.TreeSet;
public class PlacementCell {
    public static void main(String[] args) {
        TreeSet<Integer> ascending = new TreeSet<>();

        ascending.add(50);
        ascending.add(52);
        ascending.add(55);
        ascending.add(30);
        ascending.add(80);
        ascending.add(50);

        System.out.println("Store unique company registration numbers " + ascending);

        System.out.println("\nFrist Registation Number is ->"+ ascending.first());
        System.out.println("\nFrist Registation Number is ->"+ ascending.last());

        System.out.println("\nPrint the Registation Betweent Give the Range->" + ascending.subSet(30,true,52,true));
    }
}
