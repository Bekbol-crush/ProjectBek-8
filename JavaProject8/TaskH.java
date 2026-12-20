import java.util.Scanner;

class Fraction {
    int numerator, denominator;

    Fraction(int numerator, int denominator) {
        this.numerator = numerator;
        this.denominator = denominator;
    }

    int gcd(int a, int b) {
        a = Math.abs(a);
        b = Math.abs(b);

        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }

        return a;
    }

    Fraction add(Fraction other) {
        int num = numerator * other.denominator
                + other.numerator * denominator;

        int den = denominator * other.denominator;

        int g = gcd(num, den);

        num /= g;
        den /= g;

        if (den < 0) {
            num = -num;
            den = -den;
        }

        return new Fraction(num, den);
    }

    public String toString() {
        return numerator + "/" + denominator;
    }
}

public class TaskH {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Fraction f1 = new Fraction(sc.nextInt(), sc.nextInt());
        Fraction f2 = new Fraction(sc.nextInt(), sc.nextInt());

        Fraction result = f1.add(f2);

        System.out.println(result);
    }
}
