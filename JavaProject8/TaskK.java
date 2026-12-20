import java.util.*;
import java.time.*;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;

class Date implements Comparable<Date> {
    int day, month, year;

    Date(int day, int month, int year) {
        this.day = day;
        this.month = month;
        this.year = year;

        if (!isValidDate()) {
            throw new IllegalArgumentException("Invalid date!");
        }
    }

    boolean isValidDate() {
        try {
            LocalDate.of(year, month, day);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    boolean updateDate(int d, int m, int y) {
        try {
            LocalDate.of(y, m, d);

            day = d;
            month = m;
            year = y;

            return true;
        } catch (Exception e) {
            return false;
        }
    }

    String getDayOfWeek() {
        return LocalDate.of(year, month, day)
                .getDayOfWeek().toString();
    }

    long calculateDifference(Date otherDate) {
        LocalDate d1 = LocalDate.of(year, month, day);

        LocalDate d2 = LocalDate.of(
                otherDate.year,
                otherDate.month,
                otherDate.day
        );

        return Math.abs(ChronoUnit.DAYS.between(d1, d2));
    }

    void printDate() {
        LocalDate date = LocalDate.of(year, month, day);

        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("MMMM d, yyyy", Locale.ENGLISH);

        System.out.println(date.format(formatter));
    }

    public int compareTo(Date other) {
        if (year != other.year) {
            return Integer.compare(year, other.year);
        }

        if (month != other.month) {
            return Integer.compare(month, other.month);
        }

        return Integer.compare(day, other.day);
    }
}

public class TaskK {
    public static void main(String[] args) {

        Date date1 = new Date(1, 1, 2023);
        Date date2 = new Date(15, 5, 2024);

        try {
            Date invalid = new Date(31, 2, 2023);
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid date!");
        }

        date1.updateDate(10, 3, 2023);

        System.out.println("Updated date:");
        date1.printDate();

        System.out.println("Day of week: " +
                date1.getDayOfWeek());

        System.out.println("Difference: " +
                date1.calculateDifference(date2) + " days");

        ArrayList<Date> dates = new ArrayList<>();

        dates.add(new Date(20, 12, 2024));
        dates.add(new Date(5, 1, 2022));
        dates.add(new Date(10, 6, 2023));
        dates.add(new Date(1, 1, 2023));

        Collections.sort(dates);

        System.out.println("Sorted dates:");

        for (Date d : dates) {
            d.printDate();
        }
    }
}
