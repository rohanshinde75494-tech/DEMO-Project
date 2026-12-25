public class tostring {
    public static void main(String[] args) {
        student s1=new student();
        s1.name="rohan";
        s1.age=21;
        System.out.println(s1.toString());
    }
}
class student{
   String name;
   int age;
   @Override
    public String toString()
    {
        return (name +" , "+age);
    }
}
