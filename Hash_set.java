import java.util.*;
public class Hash_set {
    public static void main(String[] args) {
        Set<Integer> bades = new HashSet<>();

        bades.add(104);
        bades.add(102);
        bades.add(103);
        bades.add(101);

        //Checking membership
        System.out.println("Checking membership : " + bades.contains(102));

        //removing
        bades.remove(103);
        System.out.println(bades);
    }
}
