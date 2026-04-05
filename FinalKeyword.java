final class Shape{
    final double pI=3.14159;
    void showpi(){
        System.out.println("Value of pi: " +pI);
        //pi=3.1415; // This will cause a compile-time error because pi is final
    }
}
class Circle extends Shape {
    void showpi()
    {   pI=3.1415; // This will cause a compile-time error because pi is final
        System.out.println("Value of pi: " +pI);
    }
    void area(double radius){
        double area= pi*radius*radius;
        System.out.println("Area of circle: " +area);
    }
}
public class FinalKeyword {
    public static void main(String args[]){
        Circle c=new Circle();
        c.showpi();
        c.area(5);
    }
}