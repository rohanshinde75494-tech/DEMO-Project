import java.util.List;
import java.util.Iterator;
import java.util.LinkedList;
public class linklist {
    

    public static void main(String[] args) {
        List<Integer> list=new LinkedList<>();
        list.add(10);
        list.add(20);
        list.add(30);
        list.add(40);
        list.add(50);

        // for(int i=0;i<list.size();i++)
        // {
        //     System.out.println(list.get(i));
        // }

        //----------------iterator------------------

        Iterator<Integer> it= list.iterator();

        while(it.hasNext())
        {
            System.out.println(it.next());
        }
    }
}
