package library;

class Engine {
    private String type;        // private — encapsulation
    private int horsepower;

    Engine(String type, int horsepower) {
        this.type = type;
        this.horsepower = horsepower;
    }

    public void start() {
        System.out.println(type + " engine started!");
    }
}

 class Car {
    private String brand;       // private — encapsulation
    private Engine engine;      // composition

    Car(String brand, Engine engine) {
        this.brand = brand;
        this.engine = engine;
    }

    public void drive() {
        engine.start();
        System.out.println(brand + " is driving! with the engine ");
    }
}
class Main{
    public static void main(String[]args){
        Engine e = new Engine("diesel",200);
        Car c = new Car("tata",e);
        c.drive();
        e.start();

    }
}


