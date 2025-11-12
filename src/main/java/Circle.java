public class Circle extends Shape {
    int radius;

    Circle(int r) {
        this.radius = r;
    }

    @Override
    double getArea() {
        return this.radius * this.radius * Math.PI;
    }
}
