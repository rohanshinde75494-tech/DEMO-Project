public class anomclass {
    public static void main(String[] args) {
        
     // person p1=new person();

    //  p1.display();

      person p2=new person(){
      @Override
           void display(){
            System.out.println("I am a guest !");
        }
      };
      p2.display();

    }
}
class person
{
   void display(){
    System.out.println("i am a person");
   }
}
