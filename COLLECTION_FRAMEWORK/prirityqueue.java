import java.util.*;
public class prirityqueue {
    
    public static void main(String[] args) {
        PriorityQueue<Integer> pq= new PriorityQueue<>();

        pq.offer(10);
         pq.offer(20);
          pq.offer(30);
       pq.offer(40);
        pq.offer(50);

       System.out.println(pq.poll());
         System.out.println(pq.poll());
            System.out.println(pq.poll());
       System.out.println(pq.poll());
       System.out.println(pq.poll());

    }
}
