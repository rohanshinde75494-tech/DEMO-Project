public class sup {
    public static void main(String[] args) {

  enggstudent s1=new enggstudent("rohan",20,95,"GCOEY");
          s1.print();
          System.out.println(s1);
        
    }
}
class student{
    String name;
    int age;
    int marks;
     student(String name,int age,int marks)
     {
        this.name=name;
        this.age=age;
        this.marks=marks;
     }
     student(){

     }
     void print(){
        System.out.println(name +" ,"+age+ " ,"+marks);
     }
}
class enggstudent extends student{

    String college;
    enggstudent(String name,int age,int marks ,String college){
        super(name,age,marks);
        this.college=college;
        super.print();

    }
      

}