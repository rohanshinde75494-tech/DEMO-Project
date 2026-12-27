import java.util.List;
import java.util.ArrayList;

public class wildcard {
    public static void main(String[] args) {
        
    
      List<dog> dogs=new ArrayList<>();
      dogs.add(new dog());
      dogs.add(new dog());
      fun(dogs);
    }
      static void fun(List<? extends animal> values){
        animal a=values.get(0);
        System.out.println(values.get(0));
      }




    }

class animal{
    public void eat(){

    }
    public void sound(){

    }
}
class dog extends animal{
    public void bark(){
        System.out.println("barking");
    }
}
