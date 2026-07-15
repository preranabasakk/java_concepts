package vehicle;

public class Bike extends Vehicle{
   private boolean hasCarrier;

   public Bike(String brand,int speed,boolean hasCarrier){
      super(brand,speed);
         this.hasCarrier=hasCarrier;
   }
   public boolean getHasCarrier(){
      return hasCarrier;
   }
   public void setHasCarrier(boolean hasCarrier){
      this.hasCarrier=hasCarrier;
   }
   public void wheelie(){
      System.out.println("can do wheelie");
   }
   public void move(){
      System.out.println(getBrand()+"moves with"+getSpeed());
   }
}
