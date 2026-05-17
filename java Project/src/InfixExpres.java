public class InfixExpres {
    public static int findFirstOpeartor(String s){
        int count  = 0;
        for(char c : s.toCharArray()){
            if(c == '+' || c=='-'|| c=='*' || c=='/'){
                return count;
            }
            count++;
        }
        return 0;
    }
    public static void main(String[] args) {
        String s = "521+-";
        int k = findFirstOpeartor(s);
        int copied = k;
        int i = 1;int value = Integer.parseInt(String.valueOf(s.charAt(0)));
        while (i<=(s.length()-copied) && k<s.length()){
            if(s.charAt(k)=='*'){
                value*=Integer.parseInt(String.valueOf(s.charAt(i)));
            } else if (s.charAt(k)=='+') {
                value+=Integer.parseInt(String.valueOf(s.charAt(i)));
            } else if (s.charAt(k)=='-') {
                value-=Integer.parseInt(String.valueOf(s.charAt(i)));
            }
            else {
                value/=Integer.parseInt(String.valueOf(s.charAt(i)));
            }
            i++;k++;
        }
        System.out.println(value);
    }
}
