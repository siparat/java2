public class Triangle extends Shape {
    int a;
    int h;

    Triangle(int a, int h) {
        this.a = a;
        this.h = h;
    }

    @Override
    double getArea() {
        return (this.a * this.h)/2;
    }
}
