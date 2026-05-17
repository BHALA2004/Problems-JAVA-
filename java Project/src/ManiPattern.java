public class ManiPattern {
    public static void main(String[] args) {
        int n = 5;int value = 1;int i = 1;int j = 1;
        for(i = 1;i<=n;i++){
            int hold = value;
            for(j = 1;j<=i;j++){
                System.out.print(value+" ");
                value--;
            }
            value=hold+j;
            System.out.println();
        }

    }
}
