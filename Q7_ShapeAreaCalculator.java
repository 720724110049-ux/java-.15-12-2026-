import java.util.ArrayList;
import java.util.List;

abstract class Shape {
    protected String name;

    Shape(String name) {
        this.name = name;
    }

    abstract double area();

    void display() {
        System.out.printf("%s area: %.2f%n", name, area());
    }
}

class Circle extends Shape {
    private double radius;

    Circle(double radius) {
        super("Circle");
        this.radius = radius;
    }

    @Override
    double area() {
        return Math.PI * radius * radius;
    }
}

class Rectangle extends Shape {
    private double length;
    private double width;

    Rectangle(double length, double width) {
        super("Rectangle");
        this.length = length;
        this.width = width;
    }

    @Override
    double area() {
        return length * width;
    }
}

class Triangle extends Shape {
    private double base;
    private double height;

    Triangle(double base, double height) {
        super("Triangle");
        this.base = base;
        this.height = height;
    }

    @Override
    double area() {
        return 0.5 * base * height;
    }
}

public class Q7_ShapeAreaCalculator {
    public static void main(String[] args) {
        List<Shape> shapes = new ArrayList<>();
        shapes.add(new Circle(5));
        shapes.add(new Rectangle(8, 4));
        shapes.add(new Triangle(6, 7));

        Shape largest = null;
        System.out.println("Shape areas:");
        for (Shape shape : shapes) {
            shape.display(); // Runtime polymorphism calls the correct area()
            if (largest == null || shape.area() > largest.area()) {
                largest = shape;
            }
        }

        System.out.println("\\nShape with largest area:");
        largest.display();
    }
}

/*
Shape is abstract because a general Shape has no single meaningful area
formula. Only concrete shapes such as Circle, Rectangle, and Triangle
should be instantiated.
*/
