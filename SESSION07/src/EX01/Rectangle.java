package EX01;

public class Rectangle {
    private double length;
    private double width;

    public Rectangle() {
        this.length = 1;
        this.width = 1;
    }

    public Rectangle(double length, double width) {
        this.length = length;
        this.width = width;
    }

    public double getArea() {
        return this.length * this.width;
    }

    public double getPerimeter() {
        return (this.length + this.width) * 2;
    }

    public void display() {
        System.out.println("Hinh chu nhat: ");
        System.out.println("Chieu dai: " +  this.length);
        System.out.println("Chieu rong: " + this.width);
        System.out.println("Dien tich: " +  this.getArea());
        System.out.println("Chu vi: " +  this.getPerimeter());
    }
}

