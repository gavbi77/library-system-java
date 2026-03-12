import java.util.ArrayList;

public class Library {

    private ArrayList <Book> books = new ArrayList<>();

    public void addBook(Book book) {
        books.add(book);
    }

    public void listBooks() {

        for (Book book : books) {

            String status;

            if (book.isAvailable()) {
                status = "Disponível";
            } else {
                status = "Emprestado";
            }

            System.out.println(book.getTitle() + " - " + book.getAuthor() + " | " + status);
        }
    }
}
