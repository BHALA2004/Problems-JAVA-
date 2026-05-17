package AlgoTutorDSASheet.Arrays;

import recursive.LinearSearch;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class MapSumIBM {
    public static void main(String[] args) {
        List<String> list = new ArrayList<>();
        List<String> newList  = new ArrayList<>();
        list.add("Bala");
        list.add("Danush");
        list.add("Bala");
        list.add("Kumar");
        Map<String,Integer> hashMap = new HashMap<>();
        for (int i = 0;i<list.size();i++){
            if(!hashMap.containsKey(list.get(i))){
                hashMap.put(list.get(i),0);
                String s = list.get(i);
                newList.add(s);
            }
            else if(hashMap.containsKey(list.get(i))){
                hashMap.put(list.get(i),hashMap.get(list.get(i))+1);
                String s = list.get(i)+hashMap.get(list.get(i));
                newList.add(s);

            }

        }
        System.out.println(newList);
    }
}
