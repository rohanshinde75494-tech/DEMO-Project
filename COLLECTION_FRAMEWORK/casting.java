

public class casting {
    public static void main(String[] args) {
        animal a=new dog();
        a.sound();
     //    a.bark(); -------------->>Not accept because a refers to animal class 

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
