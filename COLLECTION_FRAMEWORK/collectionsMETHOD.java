import java.util.*;
public class collectionsMETHOD {
    public static void main(String[] args) {
        

        Collection<Integer> c=new ArrayList<>();
        c.add(1);
        c.add(2);
        c.add(3);
        c.add(4);

        // System.out.println("size checking : "+c.size());
        //  //======================>>check the size

        // System.out.println("Check is empty or not : "+c.isEmpty());
        //          //=====================check the array is empty or

        // System.out.println("Check the value is present in lost or not : "+c.contains(2));

        // System.out.println(c.add(5));

        // System.out.println(c.remove(2));

        // for(int i : c){
        //           System.out.println(i);
        // }

        c.addAll(List.of(6,7,8,9,0));
        System.out.println(c);

        System.out.println(c.containsAll(List.of(1,2)));

        c.removeAll(List.of(1,2));
        System.out.println(c);

        c.retainAll(List.of(8,9,7,11));
        System.out.println(c);


        c.clear();
        System.out.println(c);
    }
}
