import java.util.Scanner;

class Book {
    String title, author;
    int year;

    Book(String title, String author, int year) {
        this.title = title;
        this.author = author;
        this.year = year;
    }
}

public class TaskJ {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        Book[] books = new Book[n];

        for (int i = 0; i < n; i++) {
            books[i] = new Book(
                    sc.next(), sc.next(), sc.nextInt()
            );
        }

        for (Book b : books) {
            if (b.year > 2000) {
                System.out.println(
                        b.title + " " + b.author + " " + b.year
                );
            }
        }
    }
}
