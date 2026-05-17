public class Pattern8 {
    public static void main(String[] args) {
        String  s = "Balah";int mid = s.length()/2;
        for(int i = 0;i<s.length();i++){
            for(int j = 0;j<s.length();j++){
                if(i==j || j==mid){
                    System.out.print(s.charAt(i));
                }
                else if(i+j==s.length()-1 ){
                    System.out.print(s.charAt(i));
                } else if (i==mid) {
                    System.out.print(s.charAt(j));
                } else {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }
}
