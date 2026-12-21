

public class parameterizedconst {
   public static void main(String[] args) {
     
      student s1 =new student("rohan",21,51,"GCOEY");
      System.out.println(s1.name);
      System.out.println(s1.age);
      System.out.println(s1.rollno);
      System.out.println(s1.college);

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
    student(){
        
    }
}
