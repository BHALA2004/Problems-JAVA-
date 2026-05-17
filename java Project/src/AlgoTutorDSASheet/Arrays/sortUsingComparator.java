package AlgoTutorDSASheet.Arrays;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class sortUsingComparator implements Comparator<String>{



    public int compare(String  s1,String s2){
//        if(s1.compareTo(s2)>0){
//            return -1;
//        } else if (s1.compareTo(s2)<0) {
//            return 1;
//        }
//        else {
//            return 0;
//        }


       return s1.compareTo(s2);
    }



    public static void main(String[] args) {
        List<String> k = new ArrayList<>();
        List<Integer> m = new ArrayList<>();
        m.add(10);
        m.add(2);
        m.add(7);
        Collections.sort(m);
        k.add("Mani");
        k.add("Alagu");
        k.add("Bala");
        System.out.println(k);
        Collections.sort(k,new sortUsingComparator());
        Collections.reverseOrder();
        System.out.println(k);
    }

}
