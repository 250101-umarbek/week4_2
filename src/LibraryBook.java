class LibraryBook {
    private String bookTitle;
    private String author;
    private int pages;

    public LibraryBook() {
        this.bookTitle = "Unknown";
        this.author = "Unknown";
        this.pages = 1;
    }

    public void setBookTitle(String bookTitle) {
        this.bookTitle = bookTitle;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public void setPages(int pages) {
        if (pages > 0) {
            this.pages = pages;
        } else {
            System.out.println("Pages must be greater than 0");
        }
    }

    public String getBookTitle() { return bookTitle; }
    public String getAuthor() { return author; }
    public int getPages() { return pages; }

    public boolean isThick() {
        return this.pages > 500;
    }
}
