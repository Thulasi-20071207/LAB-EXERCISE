import java.util.*;

class Shape {
    void display() {
        System.out.println("Shape Class");
    }
}

class Circle extends Shape {
    double r;

    void area(double r) {
        this.r = r;
        System.out.println("Area of Circle = " + (3.14 * r * r));
    }
}

class Rectangle extends Shape {
    void area(double l, double w) {
        System.out.println("Area of Rectangle = " + (l * w));
    }
}

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Name: G.THULASI");
        System.out.println("Register Number: 2117250020485");

        Circle c = new Circle();
        Rectangle r = new Rectangle();

        System.out.print("Enter radius: ");
        double radius = sc.nextDouble();

        System.out.print("Enter length: ");
        double l = sc.nextDouble();

        System.out.print("Enter width: ");
        double w = sc.nextDouble();

        if (radius < 0 || l < 0 || w < 0) {
            System.out.println("Invalid input");
        } else {
            c.display();
            c.area(radius);
            r.display();
            r.area(l, w);
        }
    }
}
