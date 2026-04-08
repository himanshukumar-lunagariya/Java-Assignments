/* reate an abstract class Shape and implement subclasses like Circle and Rectangle */

package oops;

public class Circle extends Shape {

    Circle(double radius) {
        this.radius = radius;
    }

    @Override
    public void area() {
        area =  Math.PI * radius * radius;
        System.out.println("Area of Circle is: " + area);
    }

    @Override
    public void perimeter() {
        perimeter =  2 * Math.PI * radius;
        System.out.println("Perimeter of Circle is: " + perimeter);
    }

    public static void main(String[] args) {
        Circle circle = new Circle(2.5);
        circle.area();
        circle.perimeter();
    }
}
