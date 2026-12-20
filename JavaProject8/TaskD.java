import java.util.Scanner;

class Temperature {
    String city;
    int value;

    Temperature(String city, int value) {
        this.city = city;
        this.value = value;
    }

    int getTemperature() {
        return value;
    }
}

public class TaskD {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        Temperature[] records = new Temperature[n];

        int max = Integer.MIN_VALUE;

        for (int i = 0; i < n; i++) {
            records[i] = new Temperature(
                    sc.next(), sc.nextInt()
            );

            max = Math.max(max, records[i].getTemperature());
        }

        for (Temperature t : records) {
            if (t.getTemperature() == max) {
                System.out.println(t.city + " " + t.value);
            }
        }
    }
}