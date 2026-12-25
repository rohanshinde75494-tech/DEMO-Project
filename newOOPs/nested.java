public class nested {
    
    public static void main(String[] args) {
        
      // outer.inner n=new outer.inner();
     outer.inner.printmsg();
    }

}
class outer{

    static class inner{
          
      static  void printmsg(){
            System.out.println("INNER class !");
        }
        
    }
}
