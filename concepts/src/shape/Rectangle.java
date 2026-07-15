package shape;

public class Rectangle extends Shape {
    int length=10;
    int  breadth=7;
    public void area(){
        int area=length*breadth;
        System.out.println("area of rectangle is"+ area);
    }
}
