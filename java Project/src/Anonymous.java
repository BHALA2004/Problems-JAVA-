import java.util.Collections;

interface Normal{

    void print();
    void printing();

}

public class Anonymous {
    public static void main(String[] args) {
        Normal normal = new Normal() {
            @Override
            public void print() {
                System.out.println("Print");
            }

            @Override
            public void printing() {
                System.out.println("printing");
            }
        };

        normal.print();
        normal.printing();

        normal.printing();
        normal.print();
        Collections collections;
    }
}
