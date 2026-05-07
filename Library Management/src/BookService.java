import java.sql.*;
import java.util.Scanner;

public class BookService {

    public static void addBook(Scanner sc) {
        try (Connection con = DBConnection.getConnection()) {

            System.out.println("Book Title: ");
            String title = sc.nextLine();

            System.out.println("Author: ");
            String author = sc.nextLine();

            System.out.println("Genre: ");
            String genre = sc.nextLine();

            System.out.println("Price: ");
            double price = sc.nextDouble();
            sc.nextLine();

            System.out.println("Quantity: ");
            int quantity = sc.nextInt();
            sc.nextLine();

            String sql = "INSERT INTO books (title, author, genre, price, quantity) VALUES (?, ?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, title);
            ps.setString(2, author);
            ps.setString(3, genre);
            ps.setDouble(4, price);
            ps.setInt(5, quantity);

            ps.executeUpdate();

            System.out.println("✅ Book added successfully.");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void viewBooks() {
        try (Connection con = DBConnection.getConnection()) {

            String sql = "SELECT * FROM books";
            Statement stmt = con.createStatement();
            ResultSet rs = stmt.executeQuery(sql);

            System.out.printf("\n%-5s %-25s %-20s %-15s %-10s %-10s\n",
                    "ID", "Title", "Author", "Genre", "Price", "Qty");

            while (rs.next()) {
                System.out.printf("%-5d %-25s %-20s %-15s %-10.2f %-10d\n",
                        rs.getInt("book_id"),
                        rs.getString("title"),
                        rs.getString("author"),
                        rs.getString("genre"),
                        rs.getDouble("price"),
                        rs.getInt("quantity"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}