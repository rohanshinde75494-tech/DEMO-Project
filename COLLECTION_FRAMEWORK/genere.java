
public class genere {
    public static void main(String[] args) {
        student s=new student(10);
        student s1=new student("rohan");
        student s2=new student(true);
        s1.display();
        s2.display();
        s.display();

        Integer n=(Integer) s.getvalue();
        System.out.println(n+5);

    }
}

class student{

    private Object obj;

    student(Object obj){
        this.obj=obj;

    }

    Object getvalue(){
        return this.obj;
    }
    public void setvalue(Object obj){
        this.obj=obj;
    }
    void display(){
        System.out.println(this.obj);
    }

}
