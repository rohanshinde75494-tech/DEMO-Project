import java.util.*;
public class treeset {
    public static void main(String[] args) {
        TreeSet<Integer> ts=new TreeSet<>();


        Set<Integer> set2 =new TreeSet<>(List.of(2,5,7,9));


        // System.out.println(set2);

        ts.add(1);
        ts.add(10);
        ts.add(20);
        ts.add(30);
        ts.add(90);
        // System.out.println(ts.first());
        // System.out.println(ts.last());

        // System.out.println(ts.headSet(30));
        // System.out.println(ts.tailSet(30));
        // System.out.println(ts.subSet(10, 30));


        //==============NEVIGABLE SET=======================

        System.out.println(ts.lower(30));
        System.out.println(ts.floor(30));

        System.out.println(ts.pollFirst());
        System.out.println(ts);
        System.out.println(ts.pollLast());
        System.out.println(ts);

        System.out.println(ts.descendingSet());
        System.out.println();
    }
}
