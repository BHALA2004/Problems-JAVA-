public class Ways {
    static int num = 0;
    public static void find(String up,int target){
        if(target==0){
            System.out.println(up);
            num++;
            return;
        }
        for (int i = 1;i<=2 && i<=target;i++){
            find(up+i,target-i);
        }

    }
    public static void main(String[] args) {
        int n = 4;String p = "";
        find(p,n);
        System.out.println(num);


    }
}
