package shape;

public class Circle extends Shape {
    double pi =3.14;
    int radius=10;
    public void area(){
        double area= pi*radius*radius;
        System.out.println("area of circle is"+ area);
    }
}
