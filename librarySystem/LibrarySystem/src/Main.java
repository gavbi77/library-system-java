import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Library library  = new Library();
        Scanner scanner = new Scanner(System.in);

        int option;

        do {

            System.out.println("\n===== SISTEMA DE BIBLIOTECA =====");
            System.out.println("1 - Cadastrar livro");
            System.out.println("2 - Listar livros");
            System.out.println("0 - Sair");

            option = scanner.nextInt();
            scanner.nextLine();

            if (option == 1) {

                System.out.println("Digite o título:");
                String title = scanner.nextLine();

                System.out.println("Digite o autor:");
                String author = scanner.nextLine();

                Book book = new Book(title, author);

                library.addBook(book);

                System.out.println("Livro cadastrado com sucesso!");

            }

            else if (option == 2) {

                library.listBooks();

            }

        } while (option != 0);

        System.out.println("Sistema encerrado.");

    }
}
