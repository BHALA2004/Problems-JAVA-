package Zoho.Pattern;

public class ProgramPattern {
    public static void main(String args[])
    {
        int temp=6;
        String str="program";
        for(int i=0;i<7;i++)
        {
            for(int j=0;j<7;j++)
            {
                if(i==j){
                    System.out.print(str.charAt(i));
                } else if (j==str.length()-i-1) {
                    System.out.print(str.charAt(j));
                }
                else {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }

}
