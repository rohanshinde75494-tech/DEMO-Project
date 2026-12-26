

public class casting {
    public static void main(String[] args) {
        animal a=new dog();
        //---------------------->>UPCASTING
        a.sound();
     //    a.bark(); -------------->>Not accept because a refers to animal class 


     //------------>down casting
     Object obj="rohan";
     //String s=obj;------------>> give error because object cannot identify the string type
     String s=(String)obj;
     System.out.println(s);

    }

}
class animal{
    void sound(){
        System.out.println("animal making sound !");
    }
}
class dog extends animal{
    public void bark(){
        System.out.println("dog is barking !");
    }
}
