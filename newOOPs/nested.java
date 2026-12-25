public class nested {
    
    public static void main(String[] args) {
        
      // outer.inner n=new outer.inner();
      //outer.inner.printmsg();
       a.b n=new a().new b();
       n.display();

    }

}
class outer{

    static class inner{
          
      static  void printmsg(){
            System.out.println("INNER class !");
        }
        
    }
}

class a{

    class b{
        void display(){
            System.out.println("Hello world !");
        }
    }
}
