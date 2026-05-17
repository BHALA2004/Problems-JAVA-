public class Pattern07 {
    public static void main(String[] args) {
        int[] arr = {11,1,9,3,6,10,8,11,12};
        int secondMax = Integer.MIN_VALUE;
        int firstMAx = Integer.MIN_VALUE;
        for (int i = 0;i<arr.length;i++){
            if(arr[i]>firstMAx){
                secondMax=firstMAx;
                firstMAx=arr[i];
                continue;
            }
            if (arr[i]>secondMax && secondMax<firstMAx && arr[i]!=firstMAx){
                secondMax=arr[i];
            }
        }
        System.out.println(firstMAx);
        System.out.println(secondMax);
    }
}
