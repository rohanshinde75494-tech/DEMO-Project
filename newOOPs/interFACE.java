public class interFACE {
    public static void main(String[] args) {
        

        car c1=new fuelcar();
        car c2 =new elecar();
      c1.start();
      c1.accelerate();
      c1.brake();
      System.out.println();
      c2.start();
      c2.accelerate();
      c2.brake();
        
    }
}
  interface  car{

       void accelerate();
       void start();
       void brake();


  }
  class fuelcar implements car{

   public void start(){
        System.out.println("fuel car is Starting !");
    }
    public void brake(){
        System.out.println("fuel car is stopping ");
    }
   public void  accelerate(){
        System.out.println("fuel car is acceleratring");
    }
}

  class elecar implements car{
    public void start(){
        System.out.println("Electric car srtarted");
    }
    public void accelerate(){
        System.out.println("electric car is accelerating ");
    }
    public void brake(){
        System.out.println("Electric car is sytopping");
    }
  }
