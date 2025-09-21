import java.util.Scanner;
abstract class Shape{
    abstract void shape();
}
class Circle extends Shape{
    int area = 0; 
    Scanner sc = new Scanner(System.in);
    @Override
    public void shape(){
        System.out.print("Enter the radius: ");
        int radius = sc.nextInt();
        // Area = π×r2
        area = (int) 3.14 * (radius * radius);
        System.out.println("Circle Area: "+area);
    }
}

class Rectangle extends Shape{
    Scanner sc = new Scanner(System.in);
    int area = 0;
    @Override
    void shape(){
        // Area = length × width
        int length ; int width;
        System.out.print("Enter the length: ");
        length = sc.nextInt();
        System.out.print("Enter the width: ");
        width = sc.nextInt();
        area = length * width;
        System.out.println("Reactangle Area: "+area);
    }
}
public class sixth_ {
    public static void main(String[] args) {
        //  Program: Abstract class Shape with abstract area(), subclasses Circle & Rectangle.
        Circle obj = new Circle();
        obj.shape(); // Circle.....
        Rectangle obj1 = new Rectangle();
        obj1.shape(); // Reactangle.....
    }
}
