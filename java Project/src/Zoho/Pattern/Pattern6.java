package Zoho.Pattern;

public class Pattern6 {
    public static void main(String[] args) {
        System.out.println("Try programiz.pro");
        int k=0,temp=k,n=5;

        for(int i=1;i<=n;i++)
        {

            if(i<=n/2+1)
            {
                int j=1;
                k=k+i;
                temp=k;
                for(j=1;j<=i;j++)
                {
                    System.out.print(k+"  ");
                    k--;
                }
                k=temp;
            }
            else
            {
                k=k+n-i+1;
                temp=k;

                int j=1;
                for( j=1;j<=n-i+1;j++)
                {
                    System.out.print(k+"  ");
                    k--;
                }
                k=temp;
            }
            System.out.println();

        }
    }
}
