public class Pattern9 {
    public static void main(String[] args) {
        int n = 5;int inc = -1;int count = 0;
        for(int i = 1;i<=n;i++){
            for (int j = 1;j<=(n-i);j++){
                System.out.print(" ");
            }
            inc*=-1;
            count+=inc;
            for(int j = 1;j<=n;j++){
                System.out.printf("%3d",count);
                System.out.print(" ");
                count+=inc;
            }
            count=count+n;
            System.out.println();
        }
    }
}
