/* reate an abstract class Shape and implement subclasses like Circle and Rectangle */

package oops;

public class Rectangle extends Shape {

    Rectangle(double side) {
        this.side = side;
    }

    @Override
    public void area() {
        area = side * side;
        System.out.println("Area of Rectangle is: " +area);
    }

    @Override
    public void perimeter() {
        perimeter = 4 * side;
        System.out.println("Perimeter of Rectangle is: " +perimeter);
    }

    public static void main(String[] args) {
        Rectangle rectangle = new Rectangle(5.5);
        rectangle.area();
        rectangle.perimeter();
    }
}
