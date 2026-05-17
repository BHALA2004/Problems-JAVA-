public class Methods {
    public static void main(String[] args) {

        //Give input as numbers and get output as String
        String string =  Integer.toString(23);
        System.out.println(string);

        //give input as String and get output as primitive
        int num = Integer.parseInt(string);
        System.out.println(num);

        //
        String string1 = String.valueOf(8734);
        System.out.println(string1);

        Integer.valueOf(734);

        Integer integer = 100;
        System.out.println(integer.intValue());

    }
}
