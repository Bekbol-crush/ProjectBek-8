import java.util.Scanner;

class Student {
    String name, surname;
    int grade;

    Student(String name, String surname, int grade) {
        this.name = name;
        this.surname = surname;
        this.grade = grade;
    }
}

public class TaskA {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        Student[] students = new Student[n];

        for (int i = 0; i < n; i++) {
            students[i] = new Student(
                    sc.next(), sc.next(), sc.nextInt()
            );
        }

        for (Student s : students) {
            if (s.grade > 75) {
                System.out.println(
                        s.name + " " + s.surname + " " + s.grade
                );
            }
        }
    }
}