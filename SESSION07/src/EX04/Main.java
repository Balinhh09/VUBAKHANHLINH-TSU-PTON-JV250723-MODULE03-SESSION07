package EX04;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        Student[]  students = {
                new Student("Bob",21,"A1",7.0),
                new Student("Eve",20,"A1",8.0),
                new Student("Mike",21,"A2",7.5),
                new Student("Ann",22,"A2",8.5),
                new Student("Charlie",19,"A3",6.0)
        };

        double minScore, maxScore;

        System.out.print("Nhap diem min: ");
        minScore = input.nextDouble();

        System.out.print("Nhap diem max: ");
        maxScore = input.nextDouble();

        input.nextLine();

        System.out.println("Danh sach sinh vien co diem trung binh tu " + minScore + " den " + maxScore + ":");

        boolean found = false;

        for (int i = 0; i < students.length; i++) {
            Student currentStudent = students[i];

            if (currentStudent.avgScore >= minScore && currentStudent.avgScore <= maxScore) {
                currentStudent.displayStudentInfo();
                found = true;
            }
        }

        if (!found) {
            System.out.println("Khong tim thay sinh vien nao trong khoang diem nay.");
        }

        input.close();
    }
}
