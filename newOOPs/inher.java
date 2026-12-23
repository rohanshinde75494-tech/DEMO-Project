public class inher {
    public static void main(String[] args) {
        
        enggstudent s1=new enggstudent();
        s1.markatt();
        s1.paper();

    }
}
class student{
    String name;
    int age;
     void markatt()
     {
        System.out.println("SAttendence Marked !");
     }
}
class enggstudent extends student{
      
void paper()
{
    System.out.println("Enginaaring graphics paper");
}

}
