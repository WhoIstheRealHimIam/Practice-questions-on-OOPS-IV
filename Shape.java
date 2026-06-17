interface Shape1 {
    double GetArea();
}


class Rectangle implements Shape1 {
    private double height;
    private double width;

    public Rectangle(double height, double width) {
        this.height = height;
        this.width = width;
    }


    @Override
    public double GetArea() {
        return height * width;
    }
}

class Circle implements Shape1 {
    private double radius;

    public Circle(double radius) {
        this.radius = radius;
    }

    @Override
    public double GetArea() {
        return Math.PI * radius * radius;
    }
}

class AreaCalculator {
    public double sumAreas(Shape1[] shapes) {
        double totalarea = 0;
        for (Shape1 shape : shapes) {
            totalarea += shape.GetArea();
        }
        return totalarea;
    }
}

public class Shape {
    public static void main(String[] args) {
        Shape1[] shapes = new Shape1[2];
        shapes[0] = new Rectangle(5,10);
        shapes[1] = new Circle(3);

        AreaCalculator calculator = new AreaCalculator();
        double totalArea = calculator.sumAreas(shapes);
        System.out.println("Total Area: " + totalArea);
    }
}