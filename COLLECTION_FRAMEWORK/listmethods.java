import java.util.*;
public class listmethods {
    public static void main(String[] args) {
        List<Integer> list=new ArrayList<>();
        list.add(1);
        list.add(2);
        list.add(3);

       // System.out.println(list.get(2));
      //  list.set(2,4);
        //System.out.println(list);
       // list.add(3,10);
        //System.out.println(list);
      //  list.remove(1);
      //  System.out.println(list);

        //    list.addAll(1,List.of(7,8,9));
        //    System.out.println(list);

        //    System.out.println(list.indexOf(3));

           ListIterator<Integer> it=list.listIterator(3);

           while(it.hasPrevious()){
              System.out.println(it.previous());
           }
       
    }
}
