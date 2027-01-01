import java.util.*;
public class tree {
    public static void main(String[] args) {
        
        TreeMap<Integer,String> map=new TreeMap<>();
        map.put(101,"Rohan");
        map.put(102,"Mohan");
        map.put(103,"sham");
        map.put(104,"ram");

        System.out.println(map.firstKey());
        System.out.println(map.lastKey());
        System.out.println(map.firstEntry());
         System.out.println(map.lastEntry());

         System.out.println(map.headMap(102));
         System.out.println(map.tailMap(102));
        System.out.println(map.subMap(102,104));


    }
}
