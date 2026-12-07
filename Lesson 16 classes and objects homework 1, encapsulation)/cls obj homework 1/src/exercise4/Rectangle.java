package exercise4;

public class Rectangle {
    double length;
    double width;

    public Rectangle(double length, double width) {
        this.length = length;
        this.width = width;
    }

    public double perimeter() {
        return (length + width) * 2;
    }

    public double area() {
        return length * width;
    }

    public double diagonal() {
        return Math.sqrt(
                Math.pow(length, 2) + width * width
        );
    }

    public boolean isSquare() {
        return width == length;
    }
}
