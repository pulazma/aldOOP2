public class Circle {
    private double radius;

    public Circle(double radius) {
        this.radius = radius;
    }

    public double calculateLength() {
        return 2 * Math.PI * this.radius;
    }

    public double calculateArea() {
        return Math.PI * this.radius * this.radius;
    }

    public void display() {
        System.out.println("Circle:");
        System.out.println("Radius: " + this.radius);
        System.out.println("Length: " + this.calculateLength());
        System.out.println("Area: " + this.calculateArea());
        System.out.println();
    }
}