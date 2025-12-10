package EX03;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        Person p1 = new Person();
        System.out.print("Nhap ten nguoi thu nhat: ");
        String name1 = input.nextLine();
        p1.setName(name1);
        System.out.print("Nhap tuoi nguoi thu nhat: ");
        int age1 = input.nextInt();
        p1.setAge(age1);

        input.nextLine();

        Person p2 = new Person();
        System.out.print("Nhap ten nguoi thu hai: ");
        String name2 = input.nextLine();
        p2.setName(name2);
        System.out.print("Nhap tuoi nguoi thu hai: ");
        int age2 = input.nextInt();
        p2.setAge(age2);

        input.close();

        if (age1 == age2) {
            System.out.println("Hai nguoi bang tuoi nhau");
        } else if (age1 > age2) {
            System.out.println(p1.getName() + " lon tuoi hon " + p2.getName());
        } else {
            System.out.println(p2.getName() + " lon tuoi hon " + p1.getName());
        }
    }
}
