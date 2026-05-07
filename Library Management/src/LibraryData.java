import java.sql.*;

public class LibraryData {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/mydata";
        String user = "root";
        String password = "Ayan";

        try (Connection con = DriverManager.getConnection(url, user, password)) {

            System.out.println("Connected to DB...");

            // 1. Average books issued per day
            CallableStatement cs1 = con.prepareCall("{CALL avg_books_issued_daily()}");
            ResultSet rs1 = cs1.executeQuery();

            while (rs1.next()) {
                System.out.println("Average books issued per day: " + rs1.getDouble("avg_books_per_day"));
            }

            // 2. Members who borrowed same book
            CallableStatement cs2 = con.prepareCall("{CALL members_same_book()}");
            ResultSet rs2 = cs2.executeQuery();

            System.out.println("\nMembers who borrowed same book:");
            while (rs2.next()) {
                System.out.println(rs2.getInt("member_id") + " - " + rs2.getString("name") +
                        " (Book ID: " + rs2.getInt("book_id") + ")");
            }

            // 3. Books ordered by issue date
            CallableStatement cs3 = con.prepareCall("{CALL books_by_issue_date()}");
            ResultSet rs3 = cs3.executeQuery();

            System.out.println("\nBooks by issue date:");
            while (rs3.next()) {
                System.out.println(rs3.getInt("book_id") + " - " + rs3.getString("title") +
                        " (Issued: " + rs3.getDate("issue_date") + ")");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}