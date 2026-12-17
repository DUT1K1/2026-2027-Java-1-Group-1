package davaleba2;

public class Rectangle extends Shape {
    private double height;
    private double width;

    @Override
    public double getArea() {
        return height * width;
    }

    @Override
    public double getPerimeter() {
        return 2 * (height + width);
    }

    public double getDiagonal() {
        return Math.sqrt(width * width + height * height);
    }
}
