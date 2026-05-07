
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("👤 Username: ");
        String username = sc.nextLine();

        System.out.print("🔒 Password: ");
        String password = sc.nextLine();

        if (!LoginService.login(username, password)) {
            System.out.println("❌ Login failed. Exiting...");
            return;
        }

        while (true) {

            System.out.println("\n📚 Library Management Menu");
            System.out.println("1. Add Book");
            System.out.println("2. View Books");
            System.out.println("3. Issue Book");
            System.out.println("4. Return Book");
            System.out.println("5. Exit");

            System.out.print("Choose option: ");

            int choice = sc.nextInt();
            sc.nextLine(); // clear buffer

            switch (choice) {

                case 1 -> BookService.addBook(sc);

                case 2 -> BookService.viewBooks();

                case 3 -> IssueService.issueBook(sc);

                case 4 -> ReturnService.returnBook(sc);

                case 5 -> {
                    System.out.println("🔚 Goodbye!");
                    sc.close();
                    return;
                }

                default -> System.out.println("❓ Invalid option");
            }
        }
    }
}