import java.util.*;
public class treeset {
    public static void main(String[] args) {
        TreeSet<Integer> ts=new TreeSet<>();


        Set<Integer> set2 =new TreeSet<>(List.of(2,5,7,9));


        System.out.println(set2);

        ts.add(1);
        ts.add(10);
        ts.add(20);
        ts.add(30);
        ts.add(90);
        System.out.println(ts.first());
        System.out.println(ts.last());
    }
}
