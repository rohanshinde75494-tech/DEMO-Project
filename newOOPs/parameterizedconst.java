

public class parameterizedconst {
   public static void main(String[] args) {
     
      student s1 =new student("rohan",21,51,"GCOEY");
      System.out.println(s1);

   }           
    
}
class student{
    String name;
    int age;
    int rollno;
    String college;
    student(String n,int a,int rn,String c)
    {
        name=n;
        age=a;
        rollno=rn;
        college=c;
    }
}
