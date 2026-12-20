import java.util.Scanner;

class Employee {
    String name;
    int salary;

    Employee(String name, int salary) {
        this.name = name;
        this.salary = salary;
    }
}

public class TaskI {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        Employee[] employees = new Employee[n];

        int total = 0;

        for (int i = 0; i < n; i++) {
            employees[i] = new Employee(
                    sc.next(), sc.nextInt()
            );

            total += employees[i].salary;
        }

        double average = (double) total / n;

        for (Employee e : employees) {
            if (e.salary > average) {
                System.out.println(e.name);
            }
        }
    }
}