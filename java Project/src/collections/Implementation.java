package collections;

import java.util.*;

public class Implementation {
    public void display(){
        int a = 10;
        Implementation.displaying();
    }
    public static void displaying(){

    }
    public static void main(String[] args) {

        LinkedList<Integer> stack = new LinkedList<>();
        stack.push(894);
        stack.pop();
        System.out.println(stack);
        Queue<Integer> queue = new PriorityQueue<>();
        queue.add(879134);
        System.out.println(queue);
        List<Integer> list = new ArrayList<>();
        list.add(13);
        list.add(24);
        list.add(24);
        Iterator<Integer> iterator = list.iterator();
        while (iterator.hasNext()){
            System.out.println(iterator.next());
        }
        Map<String,String> map = new HashMap<>();
        map.put(null,"kjvn");
        map.put(null,"kjwenv");
        System.out.println(map);
        Map<String,String> map1 = new TreeMap<>();
        map1.put(null,"knf");
        map1.put(null,"kmd");
        String[] strings = new String[10];
        strings[0]=null;


    }
}
