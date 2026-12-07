/**
 * interface
 */
interface Consiment {
    void calculateCharge();

}

class Document implements Consiment {
    public void calculateCharge() {
        System.out.println("Document : charge 50 rupees");
    }
}

class FragilePracile implements Consiment {
    public void calculateCharge() {
        System.out.println("Fragle Charge : 100 rupees");
    }
}

public class Main {
    public static void main(String args[]) {
        Consiment c;
        c = new Document();
        c.calculateCharge();

        c = new FragilePracile();
        c.calculateCharge();

    }
}




