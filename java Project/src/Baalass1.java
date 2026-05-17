import java.util.ArrayList;

public class Baalass1 {
    public static void main(String[] args) {
        Baalss na = (a,b) -> {
            return a+b;
        };
        System.out.println(na.display(1,2));

        ArrayList<Integer> numbers = new ArrayList<>();
        numbers.add(1);
        numbers.add(2);
        numbers.add(3);

        System.out.println(numbers.stream().map(n -> n + 2).toList());
        System.out.println(numbers);

        numbers.stream().map(n -> n + 2);

    }
}
