
public class constructor {
 
    public static void main(String[] args) {
        student s1=new student();
        System.out.println(s1.name);
        System.out.println(s1.age);
        System.out.println(s1.marks);
        System.out.println(s1.college);


    }
}
class student{
    String name;
    int age;
    int marks;
    String college;
    student(){
        name="rohan";
        age=24;
        marks=100;
        college="GCOEY";
    }
}
