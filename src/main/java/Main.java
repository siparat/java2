public class Main {
    public static void main(String[] args)
    {
        var circle = new Circle(3);
        var rectangle = new Rectangle(10, 15);
        var triangle = new Triangle(10, 4);

        System.out.println("Площадь круга - " + String.format("%.1f",circle.getArea()));
        System.out.println("Площадь прямоугольника - " + String.format("%.1f",rectangle.getArea()));
        System.out.println("Площадь треугольника - " + String.format("%.1f",triangle.getArea()));
    }
}
