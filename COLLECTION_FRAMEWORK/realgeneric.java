

public class realgeneric {
    
    public static void main(String[] args) {
        box<Integer> b1=new box<>(10);
        box<String> b2=new box<>("rohan");
        b1.display();
        b2.display();
        System.out.println(b1.getvalue()+10);
        System.out.println(b2.getvalue()+"happy");


        Integer y=ans(10);
        System.out.println(y);
    }
        public static <T> T ans(T x)
        {
            return x;
        }

        // generic methid
        //  <T>  parameter methid type(parameter value)
    

}
class box<T>{
    private T value;
    box(T value){
        this.value=value;
    }

    public T getvalue(){
        return this.value;
    }
    public void setvalue(T value){
        this.value=value;
    }
    void display(){
        System.out.println(this.value);
    }
}
