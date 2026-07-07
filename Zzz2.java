class Circle {
    private double radius;
    public Circle(double radius) {
        this.radius = radius;
    }
    public double getRadius() {
        return radius;
    }
    public double getArea() {
        return Math.PI * radius * radius;
    }
    public double getCircumference() {
        return 2 * Math.PI * radius;
    }
}
public class Zzz2 {
    public static void main(String[] args) {
        Circle circle1 = new Circle(5);
        Circle circle2 = new Circle(10);
        System.out.println("Circle 1: Radius = " + circle1.getRadius() + ", Area = " + circle1.getArea() + ", Circumference = " + circle1.getCircumference());
        System.out.println("Circle 2: Radius = " + circle2.getRadius() + ", Area = " + circle2.getArea() + ", Circumference = " + circle2.getCircumference());
    }
}