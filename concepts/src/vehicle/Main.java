package vehicle;

public class Main {
    public static void main(String []args){
        Car c = new Car("maruti",130,4);
        Bike b = new Bike("honda",100,true);
        c.move();
        c.honk();
        b.move();
        b.wheelie();
    }
}
