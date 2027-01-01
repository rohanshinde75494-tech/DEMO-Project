import java.util.*;
public class singlequeue {
    

    public static void main(String[] args) {
        Queue<Integer> queue=new ArrayDeque<>();

        queue.add(1);
        queue.offer(2);
        queue.offer(3);

        System.out.println(queue.peek());

        queue.remove();
        System.out.println(queue.peek());
    }
}
