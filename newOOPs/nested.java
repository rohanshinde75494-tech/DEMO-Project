public class nested {
    
    public static void main(String[] args) {
        
        outer.inner n=new outer.inner();
        n.printmsg();
    }

}
class outer{

    static class inner{
          
        void printmsg(){
            System.out.println("INNER class !");
        }
        
    }
}
