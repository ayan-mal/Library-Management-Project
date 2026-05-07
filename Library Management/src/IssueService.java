import java.sql.*;
import java.util.Scanner;

public class IssueService {

    public static void issueBook(Scanner sc) {

        try (Connection con = DBConnection.getConnection()) {

            System.out.print("Enter Book ID: ");
            int bookId = sc.nextInt();

            System.out.print("Enter Member ID: ");
            int memberId = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Issue Date (YYYY-MM-DD): ");
            String issueDate = sc.nextLine();

            System.out.print("Purpose / Note: ");
            String note = sc.nextLine();

            // 1️⃣ Insert into issue table
            String sql = "INSERT INTO issues (book_id, member_id, issue_date, note) VALUES (?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, bookId);
            ps.setInt(2, memberId);
            ps.setDate(3, Date.valueOf(issueDate));
            ps.setString(4, note);

            ps.executeUpdate();

            // 2️⃣ Reduce book quantity
            String updateQty = "UPDATE books SET quantity = quantity - 1 WHERE book_id = ?";
            PreparedStatement ps2 = con.prepareStatement(updateQty);
            ps2.setInt(1, bookId);
            ps2.executeUpdate();

            System.out.println("✅ Book issued successfully.");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}