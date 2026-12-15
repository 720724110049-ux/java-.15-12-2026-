import java.util.ArrayList;
import java.util.List;

abstract class LibraryItem {
    protected int id;
    protected String title;
    protected int year;
    private static int itemCount = 0;

    LibraryItem() {
        this(0, "Untitled", 0);
    }

    LibraryItem(int id, String title, int year) {
        this.id = id;
        this.title = title;
        this.year = year;
        itemCount++;
    }

    LibraryItem(LibraryItem other) {
        this(other.id, other.title, other.year);
    }

    static int getItemCount() {
        return itemCount;
    }

    abstract double lateFee(int days);

    abstract void display();

    boolean canBeBorrowed() {
        return true;
    }
}

class Book extends LibraryItem {
    protected String author;
    protected int pages;

    Book() {
        super();
        author = "Unknown";
        pages = 0;
    }

    Book(int id, String title, int year, String author, int pages) {
        super(id, title, year);
        this.author = author;
        this.pages = pages;
    }

    Book(Book other) {
        this(other.id, other.title, other.year, other.author, other.pages);
    }

    @Override
    double lateFee(int days) {
        return days * 2.0;
    }

    @Override
    void display() {
        System.out.println("Book | ID: " + id + ", Title: " + title
                + ", Year: " + year + ", Author: " + author + ", Pages: " + pages);
    }
}

class ReferenceBook extends Book {
    private String edition;
    private boolean restricted;

    ReferenceBook(int id, String title, int year, String author, int pages,
                  String edition, boolean restricted) {
        super(id, title, year, author, pages);
        this.edition = edition;
        this.restricted = restricted;
    }

    @Override
    boolean canBeBorrowed() {
        return !restricted;
    }

    @Override
    double lateFee(int days) {
        return canBeBorrowed() ? super.lateFee(days) : 0.0;
    }

    @Override
    void display() {
        System.out.println("Reference Book | ID: " + id + ", Title: " + title
                + ", Year: " + year + ", Author: " + author + ", Pages: " + pages
                + ", Edition: " + edition + ", Restricted: " + restricted);
    }
}

class Magazine extends LibraryItem {
    private int issueNumber;
    private String publisher;

    Magazine() {
        super();
        issueNumber = 0;
        publisher = "Unknown";
    }

    Magazine(int id, String title, int year, int issueNumber, String publisher) {
        super(id, title, year);
        this.issueNumber = issueNumber;
        this.publisher = publisher;
    }

    Magazine(Magazine other) {
        this(other.id, other.title, other.year, other.issueNumber, other.publisher);
    }

    @Override
    double lateFee(int days) {
        return days * 1.0;
    }

    @Override
    void display() {
        System.out.println("Magazine | ID: " + id + ", Title: " + title
                + ", Year: " + year + ", Issue: " + issueNumber
                + ", Publisher: " + publisher);
    }
}

public class Q10_LibraryManagement {
    public static void main(String[] args) {
        List<LibraryItem> items = new ArrayList<>();
        items.add(new Book(1, "Java Basics", 2024, "James", 350));
        items.add(new ReferenceBook(2, "Java Reference", 2025, "Kumar",
                                    500, "3rd", true));
        items.add(new Magazine(3, "Tech Today", 2026, 12, "Tech Publications"));

        // Demonstrate a quick placeholder and a duplicate record.
        items.add(new Magazine());
        items.add(new Book((Book) items.get(0)));

        int delayDays = 5;
        System.out.println("LIBRARY CATALOGUE AND LATE FEES");
        for (LibraryItem item : items) {
            item.display();
            if (!item.canBeBorrowed()) {
                System.out.println("Late Fee: Not applicable (restricted reference item)");
            } else {
                System.out.printf("Late Fee for %d days: Rs. %.2f%n",
                                  delayDays, item.lateFee(delayDays));
            }
            System.out.println("-----------------------------------------");
        }

        System.out.println("Total library items created: " + LibraryItem.getItemCount());
    }
}
