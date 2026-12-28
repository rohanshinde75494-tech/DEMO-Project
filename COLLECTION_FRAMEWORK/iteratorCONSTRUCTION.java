
import java.util.*;
public class iteratorCONSTRUCTION {

   public static void main(String[] args) {

    String[] names={"Rohan","Mohan","Sham","ram"};

nameContainer cn=new nameContainer(names);
//      Iterator<String> it=cn.iterator();

//      while(it.hasNext())
//      {
//         System.out.println(it.next());
//      }

    for(String name : cn ){
        System.out.println(name);
    }
    
   }
}


class nameContainer implements Iterable<String>{

private String[] names;
private int size;

nameContainer(String[] names){
    this.names=names;
    this.size=names.length;
    
}
@Override
 public  Iterator<String> iterator(){
    return new nameContainerIterator();
}


private class nameContainerIterator implements Iterator<String>{
    private int pos=0;
      @Override
     public  boolean hasNext(){
        return pos<size;

     }
     public String next(){
        return names[pos++];

     }



}


}

