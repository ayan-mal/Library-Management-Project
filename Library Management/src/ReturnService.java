import java.sql.*;
import java.util.Scanner;

public class ReturnService {

    public static void returnBook(Scanner sc) {

        try (Connection con = DBConnection.getConnection()) {

            System.out.print("Enter Issue ID: ");
            int issueId = sc.nextInt();

            System.out.print("Enter Book ID: ");
            int bookId = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Return Date (YYYY-MM-DD): ");
            String returnDate = sc.nextLine();

            // Damage checking
            System.out.print("Is the book damaged? (yes/no): ");
            String damage = sc.nextLine();

            double fine = 0;
            String remarks;

            if (damage.equalsIgnoreCase("yes")) {

                System.out.print("Enter Fine Amount: ");
                fine = sc.nextDouble();
                sc.nextLine();

                System.out.print("Enter Damage Remarks: ");
                remarks = sc.nextLine();
            } else {

                remarks = "Book returned in good condition";
                System.out.println("✅ No fine required.");

            }

            //System.out.print("Enter Remarks: ");
            //String remarks = sc.nextLine();

            // 1️⃣ Insert into return table
            String sql = "INSERT INTO returns (issue_id, book_id, return_date, fine, remarks) VALUES (?, ?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, issueId);
            ps.setInt(2, bookId);
            ps.setDate(3, Date.valueOf(returnDate));
            ps.setDouble(4, fine);
            ps.setString(5, remarks);

            ps.executeUpdate();

            // 2️⃣ Increase book quantity
            String updateQty = "UPDATE books SET quantity = quantity + 1 WHERE book_id = ?";
            PreparedStatement ps2 = con.prepareStatement(updateQty);
            ps2.setInt(1, bookId);
            ps2.executeUpdate();

            System.out.println("✅ Book returned successfully.");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}