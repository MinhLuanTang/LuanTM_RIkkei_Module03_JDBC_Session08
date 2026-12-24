
interface Colorable {
    void setColor(String color);
}

class Circle implements Colorable {
    private double radius;
    private String color;

    public Circle(double radius) {
        this.radius = radius;
        this.color = "Chua co mau";
    }

    @Override
    public void setColor(String color) {
        this.color = color;
    }

    public String getColor() {
        return color;
    }

    public void displayInfo() {
        System.out.println("Circle | Ban kinh: " + radius + " | Mau: " + color);
    }
}

// Hinh chu nhat cai dat Colorable
class Rectangle implements Colorable {
    private double length;
    private double width;
    private String color;

    public Rectangle(double length, double width) {
        this.length = length;
        this.width = width;
        this.color = "Chua co mau";
    }

    @Override
    public void setColor(String color) {
        this.color = color;
    }

    public String getColor() {
        return color;
    }

    public void displayInfo() {
        System.out.println("Rectangle | Dai: " + length + ", Rong: " + width + " | Mau: " + color);
    }
}

class Square implements Colorable {
    private double side;
    private String color;

    public Square(double side) {
        this.side = side;
        this.color = "Chua co mau";
    }

    @Override
    public void setColor(String color) {
        this.color = color;
    }

    public String getColor() {
        return color;
    }

    public void displayInfo() {
        System.out.println("Square | Canh: " + side + " | Mau: " + color);
    }
}

public class CoBan3 {
    public static void main(String[] args) {
        Circle circle = new Circle(5.0);
        Rectangle rectangle = new Rectangle(6.0, 3.0);
        Square square = new Square(4.0);

        circle.setColor("Do");
        rectangle.setColor("Xanh duong");
        square.setColor("Vang");

        circle.displayInfo();
        rectangle.displayInfo();
        square.displayInfo();

        Colorable item = square;
        item.setColor("Xanh la");
        System.out.println("Mau moi cua Square: " + square.getColor());
    }
}