import java.util.Scanner;

class Point {
    int x, y;

    Point(int x, int y) {
        this.x = x;
        this.y = y;
    }

    double distance(Point p) {
        return Math.sqrt(
                Math.pow(x - p.x, 2) + Math.pow(y - p.y, 2)
        );
    }
}

public class TaskB {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Point p1 = new Point(sc.nextInt(), sc.nextInt());
        Point p2 = new Point(sc.nextInt(), sc.nextInt());

        System.out.printf("%.2f%n", p1.distance(p2));
    }
}
