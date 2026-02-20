public class LibraryTest {
    public static void main(String[] args) {
        LibraryBook book1 = new LibraryBook();
        book1.setBookTitle("Stranger things");
        book1.setAuthor("Duffer Brothers");
        book1.setPages(2400);

        LibraryBook book2 = new LibraryBook();
        book2.setBookTitle("Rocky Balboa");
        book2.setAuthor("Sylvester Stallone");
        book2.setPages(-50);

        displayBookInfo(book1);
        displayBookInfo(book2);
    }

    public static void displayBookInfo(LibraryBook b) {
        System.out.println("Title: " + b.getBookTitle());
        System.out.println("Author: " + b.getAuthor());
        System.out.println("Pages: " + b.getPages());
        System.out.println("Is it thick? " + b.isThick());
    }
}
