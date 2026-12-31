import java.util.*;
public class setmethods {
    
public static void main(String[] args) {
    
    Set<Integer> set=new LinkedHashSet<>();

    Set<Integer> set1=new LinkedHashSet<>(100);

    Set<Integer> set2 = new LinkedHashSet<>(100,0.8f);

    Set<Integer> set3 =new LinkedHashSet<>(List.of(1,2,3,4,5,6,7));


        System.out.println(set3);



}

}
