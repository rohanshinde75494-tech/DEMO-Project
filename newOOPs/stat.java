public class stat {
    
public static void main(String[] args) {
    
   student s1=new student("mohan",20,95);
   student s2=new student("rohan",22,95);
   student.college="GCOEY";

   System.out.println(s1.name);
   System.out.println(s1.college);
   System.out.println(s2.name);
   System.out.println(s2.college);

}

}
class student{
  String name;
  int age;
  int marks;
  static String college;

  student(String name,int age,int marks)
  {
    this.name=name;
    this.age=age;
    this.marks=marks;
  }
}
