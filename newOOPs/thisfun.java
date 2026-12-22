public class thisfun {

    public static void main(String[] args) {
        student s1 =new student("rohan", 23,90,"GCOEY");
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


    student(String name){
        this.name=name;
         
        
    } 
    student(String name ,int age)
    {
             this.name=name;
             this.age=age;
            
             
            
    }
   
     
    student(String name,int age ,int marks,String college)
    {
     this.name=name;
     this(name,12);
        this.marks=marks;
        this.college=college;
    }
    
}
