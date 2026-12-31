import java.util.*;
public class treemap {
    public static void main(String[] args) {
        Map<Integer,String> map=new TreeMap<>();
 
        map.put(101,"rohan");
        map.put(102,"mohan");
        map.put(103,"sham");
        map.put(104,"ram");

       System.out.println( map.size());
          System.out.println(map.isEmpty());

          System.out.println(map.put(101,"kamal"));
          System.out.println(map.get(101));

        //   System.out.println(map);
        //   map.clear();
        //   System.out.println(map);

        System.out.println(map.keySet());
        System.out.println(map.values());
    }
}
