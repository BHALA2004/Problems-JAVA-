package com.tcs;

import java.util.*;

public class FirstRepeat {
    public static int firstOccur(Map<Integer,Integer> hash){
        for(Map.Entry<Integer,Integer> hashMap : hash.entrySet()){
            if(hashMap.getValue()>1){
                return hashMap.getKey();
            }
        }
        return -1;
    }
    public static int mostOccur(Map<Integer,Integer> hash){
        int max = Integer.MIN_VALUE;int holdKey = 0;
        for(Map.Entry<Integer,Integer> hashing : hash.entrySet()){
            if(max<hashing.getValue() && hashing.getValue()>1){
                max = hashing.getValue();
                holdKey = hashing.getKey();
            }
        }
        return holdKey;
    }
    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>();
        list.add(1);
        list.add(2);
        list.add(3);
//        list.add(2);
//        list.add(3);
//        list.add(7);
//        list.add(14);
//        list.add(7);
//        list.add(7);
        Map<Integer,Integer> integerIntegerMap = new LinkedHashMap<>();
        int mostOccur = -1;boolean flag = true;
        for(int i : list){
            integerIntegerMap.put(i, integerIntegerMap.getOrDefault(i,0)+1);
        }
        if(firstOccur(integerIntegerMap)!=-1){
            System.out.println(firstOccur(integerIntegerMap));
        }
        else {
            System.out.println("None");
        }
        if(mostOccur(integerIntegerMap)!=0){
            System.out.println(mostOccur(integerIntegerMap));
        }
        else {
            System.out.println(integerIntegerMap);
        }

    }
}
