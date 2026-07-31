import java.util.ArrayList;

class Library {

    private ArrayList<Book> books;

    public Library() {
        books = new ArrayList<Book>();
    }

    public void addBook(Book book) {
        books.add(book);
        System.out.println("Book added successfully!");
    }

    public void displayBooks() {
        if (books.isEmpty()) {
            System.out.println("No books available.");
            return;
        }

        int titleWidth = "Title".length();
        int authorWidth = "Author".length();
        int yearWidth = "Year".length();

        for (Book book : books) {
            if (book.getTitle().length() > titleWidth) {
                titleWidth = book.getTitle().length();
            }
            if (book.getAuthor().length() > authorWidth) {
                authorWidth = book.getAuthor().length();
            }
            String yearText = String.valueOf(book.getYear());
            if (yearText.length() > yearWidth) {
                yearWidth = yearText.length();
            }
        }

        int gap = 3;
        titleWidth += gap;
        authorWidth += gap;
        yearWidth += gap;

        String format = "%-" + titleWidth + "s%-" + authorWidth + "s%-" + yearWidth + "s%n";

        int totalWidth = titleWidth + authorWidth + yearWidth;
        String border = "-".repeat(totalWidth);

        System.out.println("Book List:");
        System.out.println(border);
        System.out.printf(format, "Title", "Author", "Year");
        System.out.println(border);

        for (Book book : books) {
            System.out.printf(format, book.getTitle(), book.getAuthor(), String.valueOf(book.getYear()));
        }

        System.out.println(border);
    }

    public void searchBook(String searchTitle) {
        for (Book book : books) {
            if (book.getTitle().equalsIgnoreCase(searchTitle)) {
                System.out.println("Book found!");

                String titleLine = "Title: " + book.getTitle();
                String authorLine = "Author: " + book.getAuthor();
                String yearLine = "Year: " + book.getYear();

                int detailWidth = titleLine.length();
                if (authorLine.length() > detailWidth) {
                    detailWidth = authorLine.length();
                }
                if (yearLine.length() > detailWidth) {
                    detailWidth = yearLine.length();
                }

                String detailBorder = "-".repeat(detailWidth);

                System.out.println(detailBorder);
                System.out.println(titleLine);
                System.out.println(authorLine);
                System.out.println(yearLine);
                System.out.println(detailBorder);
                return;
            }
        }
        System.out.println("Book not found!");
    }
}
