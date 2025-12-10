package EX04;

public class Student {
    public String name;
    public int age;
    public String studentClass;
    public double avgScore;

    public Student(String name, int age, String studentClass, double avgScore) {
        this.name = name;
        this.age = age;
        this.studentClass = studentClass;
        this.avgScore = avgScore;
    }

    public void displayStudentInfo() {
        System.out.println("Ten: " + this.name + ", Tuoi: " + this.age + ", Lop: " + this.studentClass + ", Diem trung binh: " + this.avgScore);
    }
}
