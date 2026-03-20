import java.util.*;

class Rectangle {
    private double width;
    private double height;
    private String color;

    public Rectangle() {
        width = 1;
        height = 1;
    }

    public Rectangle(double width, double height, String color) {
        this.width = width;
        this.height = height;
        this.color = color;
    }

    public double getWidth() {
        return width;
    }

    public void setWidth(double width) {
        this.width = width;
    }

    public double getHeight() {
        return height;
    }

    public void setHeight(double height) {
        this.height = height;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public double findArea() {
        return width * height;
    }

    public double findPerimeter() {
        return 2 * (width + height);
    }
}

public class khaibaohinhcn {

    public static String formatColor(String s) {
        s = s.toLowerCase();
        return Character.toUpperCase(s.charAt(0)) + s.substring(1);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double w = sc.nextDouble();
        double h = sc.nextDouble();
        String c = sc.next();

        if (w <= 0 || h <= 0) {
            System.out.println("INVALID");
            return;
        }

        Rectangle r = new Rectangle(w, h, formatColor(c));

        int perimeter = (int) r.findPerimeter();
        int area = (int) r.findArea();

        System.out.println(perimeter + " " + area + " " + r.getColor());
    }
}