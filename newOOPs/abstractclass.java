public class abstractclass {
    public static void main(String[] args) {
        car c=new fuelcar();
        c.start();
        c.accelerate();
        c.breakcar();


    }
}
 abstract class car{
    void start(){
        System.out.println("Car is Statring !");

    }
  abstract void accelerate();
    abstract void breakcar();
}
class fuelcar extends car{

    void accelerate(){
      System.out.println("Speed up fuel car");
    }
    void breakcar(){
          System.out.println("Stop fuel car");
    }

}
class elecar extends car{
   void accelerate(){
    System.out.println("speed up electrical car");
   }
   void breakcar(){
    System.out.println("stop fuel car");
   }
}
