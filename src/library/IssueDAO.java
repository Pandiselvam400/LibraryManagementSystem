package library;

import java.sql.*;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class IssueDAO {

    // Issue a book
    public void issueBook(int bookId, int memberId) {
        String checkSql = "SELECT quantity FROM books WHERE book_id = ?";
        String issueSql = "INSERT INTO issued_books (book_id, member_id, issue_date) VALUES (?, ?, CURDATE())";
        String updateSql = "UPDATE books SET quantity = quantity - 1 WHERE book_id = ?";

        try (Connection con = DBConnection.getConnection()) {
            PreparedStatement checkPs = con.prepareStatement(checkSql);
            checkPs.setInt(1, bookId);
            ResultSet rs = checkPs.executeQuery();

            if (rs.next() && rs.getInt("quantity") > 0) {
                PreparedStatement issuePs = con.prepareStatement(issueSql);
                issuePs.setInt(1, bookId);
                issuePs.setInt(2, memberId);
                issuePs.executeUpdate();

                PreparedStatement updatePs = con.prepareStatement(updateSql);
                updatePs.setInt(1, bookId);
                updatePs.executeUpdate();

                System.out.println("✅ Book issued successfully!");
            } else {
                System.out.println("❌ Book not available.");
            }
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // Return a book with fine calculation
    public void returnBook(int issueId) {
        String fetchSql = "SELECT * FROM issued_books WHERE issue_id = ?";
        String returnSql = "UPDATE issued_books SET return_date = CURDATE(), fine = ? WHERE issue_id = ?";
        String updateQtySql = "UPDATE books SET quantity = quantity + 1 WHERE book_id = ?";

        try (Connection con = DBConnection.getConnection()) {
            PreparedStatement fetchPs = con.prepareStatement(fetchSql);
            fetchPs.setInt(1, issueId);
            ResultSet rs = fetchPs.executeQuery();

            if (rs.next()) {
                LocalDate issueDate = rs.getDate("issue_date").toLocalDate();
                LocalDate today = LocalDate.now();
                long days = ChronoUnit.DAYS.between(issueDate, today);
                double fine = days > 14 ? (days - 14) * 5.0 : 0;

                PreparedStatement returnPs = con.prepareStatement(returnSql);
                returnPs.setDouble(1, fine);
                returnPs.setInt(2, issueId);
                returnPs.executeUpdate();

                PreparedStatement updatePs = con.prepareStatement(updateQtySql);
                updatePs.setInt(1, rs.getInt("book_id"));
                updatePs.executeUpdate();

                System.out.println("✅ Book returned!");
                System.out.println("📅 Days kept: " + days);
                System.out.println("💰 Fine: ₹" + fine);
            } else {
                System.out.println("❌ Issue record not found.");
            }
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}