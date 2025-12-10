package EX01;
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Rectangle rectangle1 = new Rectangle();
        System.out.println("Hinh chu nhat 1:");
        rectangle1.display();

        System.out.println(" ");

        double length2 = 5.0;
        double width2 = 3.0;
        Rectangle rectangle2 = new Rectangle(length2, width2);
        System.out.println("Hinh chu nhat 2:");
        rectangle2.display();

        System.out.println(" ");

        System.out.println("Dien tich hinh chu nhat 1 la: " + rectangle1.getArea());
        System.out.println("Chu vi hinh chu nhat 2 la: " + rectangle2.getPerimeter());
    }
}