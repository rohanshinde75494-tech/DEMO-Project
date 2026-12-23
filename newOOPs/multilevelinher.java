public class multilevelinher {
    public static void main(String[] args) {
        
 CSEstudent s1=new CSEstudent();
     
      s1.markatt();
      s1.lab();
      s1.dsa();    


    }
}
class student {

String name;
int age;
  void markatt()
  {
    System.out.println("mark attendencr !");
  }

}
class enggstudent extends student{

    void lab()
    {
        System.out.println("Lab is attended !");
    }
}
class CSEstudent extends enggstudent{
    void dsa()
    {
        System.out.println("Attend DSA Lab !");
    }
}
