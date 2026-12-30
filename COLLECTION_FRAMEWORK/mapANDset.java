import java.util.*;
public class mapANDset {
    
    public static void main(String[] args) {
        Set<Integer> set=new HashSet<>();
        set.add(1);
        set.add(2);
        set.add(3);
        set.add(2);
        for( int i : set){
            System.out.println(set.contains(i));
        }
        System.out.println(set.contains(2));

        Map<Integer,String> map=new HashMap<>();
        map.put(101,"rohan");
        map.put(102,"mohan");
        map.put(103,"sham");
        System.out.println(map.get(101));


    }
}
