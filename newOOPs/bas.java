

public class bas {
    public static void main(String[] args) {
        student s1=new student();
        s1.name="rohan";
        s1.age=21;
        s1.marks=90;
        s1.attendence();
        System.out.println(s1.name);
        System.out.println(s1.age);
        System.out.println(s1.marks);


    }
    
}
 class student{
      String name;
      int age;
      int marks;
      void attendence()
      {
        System.out.println("student is present");
      }
}
