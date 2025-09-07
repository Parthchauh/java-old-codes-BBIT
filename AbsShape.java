abstract class Shape {
    abstract void area(); // Abstract method
}

class Triangle extends Shape {
    int length;
    int width;

    Triangle(int length,int width)
    {
        this.length = length;
        this.width = width;
    }
    // Overriding the area() method
    @Override
    void area() {
        this.length = length;
        this.width = width;
        System.out.println("Area of Triangle is: " + (0.5 * length * width));
    }
}

class Circle extends Shape {
    int radius;
    Circle(int radius)
    {
        this.radius = radius;
    }
    // Overriding the area() method
    @Override
    void area() {
        this.radius = radius;
        System.out.println("Area of Circle is: " + (3.14 * radius * radius));
    }
}

class Rectangle extends Shape {
    int length;
    int width;

    Rectangle(int length,int width)
    {
        this.length = length;
        this.width = width;
    }
    // Overriding the area() method
    @Override
    void area() {
        this.length = length;
        this.width = width;
        System.out.println("Area of Rectangle is: " + (length * width));
    }
}

public class AbsShape {
    public static void main(String[] args) {
        Triangle ob = new Triangle(10,20);
        ob.area();

        Circle ob1 = new Circle(10);
        ob1.area();

        Rectangle ob2 = new Rectangle(10,20);
        ob2.area();
    }
}
