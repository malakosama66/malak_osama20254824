/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author STUDENT
 */


class LibraryItem {
    private int itemId;
    private String title;
    private int publicationYear;

    public LibraryItem(int itemId, String title, int publicationYear) {
        this.itemId = itemId;
        this.title = title;
        this.publicationYear = publicationYear;
    }

    public int getItemId() {
        return itemId;
    }

    public void setItemId(int itemId) {
        this.itemId = itemId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getPublicationYear() {
        return publicationYear;
    }

    public void setPublicationYear(int publicationYear) {
        this.publicationYear = publicationYear;
    }

    public double calculateLateFee(int days) {
        return days * 5;
    }

    public double calculateLateFee(int days, double discount) {
        return calculateLateFee(days) -
                (calculateLateFee(days) * discount / 100);
    }

    public void displayInfo() {
        System.out.println("Item ID: " + itemId);
        System.out.println("Title: " + title);
        System.out.println("Publication Year: " + publicationYear);
    }

    @Override
    public String toString() {
        return "Item ID: " + itemId +
                ", Title: " + title +
                ", Publication Year: " + publicationYear;
    }
}

class PrintedBook extends LibraryItem {
    private final String author;
    private final int numberOfPages;

    public PrintedBook(int itemId, String title, int publicationYear,
                       String author, int numberOfPages) {

        super(itemId, title, publicationYear);
        this.author = author;
        this.numberOfPages = numberOfPages;
    }

    @Override
    public double calculateLateFee(int days) {
        return days * 7;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Author: " + author);
        System.out.println("Number of Pages: " + numberOfPages);
    }

    @Override
    public String toString() {
        return super.toString() +
                ", Author: " + author +
                ", Number of Pages: " + numberOfPages;
    }
}

class DigitalResource extends LibraryItem {
    private final String fileFormat;
    private final double fileSize;

    public DigitalResource(int itemId, String title, int publicationYear,
                           String fileFormat, double fileSize) {

        super(itemId, title, publicationYear);
        this.fileFormat = fileFormat;
        this.fileSize = fileSize;
    }

    @Override
    public double calculateLateFee(int days) {
        return days * 3;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("File Format: " + fileFormat);
        System.out.println("File Size: " + fileSize + " MB");
    }

    @Override
    public String toString() {
        return super.toString() +
                ", File Format: " + fileFormat +
                ", File Size: " + fileSize + " MB";
    }
}


public class q2 {
    public static void main(String[] args) {

        PrintedBook book = new PrintedBook(
                101, "Java Programming", 2024,
                "James Gosling", 350);

        DigitalResource resource = new DigitalResource(
                102, "Java Tutorial", 2025,
                "PDF", 25.5);

        System.out.println("PRINTED BOOK");
        book.displayInfo();

        System.out.println("----------------");

        System.out.println("DIGITAL RESOURCE");
        resource.displayInfo();

        System.out.println("----------------");

        System.out.println("Book Late Fee for 5 Days: "
                + book.calculateLateFee(5));

        System.out.println("Digital Resource Late Fee for 5 Days: "
                + resource.calculateLateFee(5));

        System.out.println("----------------");

        System.out.println("Book with 10% Discount: "
                + book.calculateLateFee(5, 10));

        System.out.println("Digital Resource with 10% Discount: "
                + resource.calculateLateFee(5, 10));

        System.out.println("----------------");

        System.out.println(book);
        System.out.println(resource);

        System.out.println("----------------");

        LibraryItem item = new PrintedBook(
                103, "OOP Java", 2023,
                "John Smith", 400);

        System.out.println("Parent Reference Late Fee: "
                + item.calculateLateFee(5));
    }
}
