package library;

import java.sql.*;

public class MemberDAO {

    // Add a new member
    public void addMember(String name, String email, String phone) {
        String sql = "INSERT INTO members (name, email, phone) VALUES (?, ?, ?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, name);
            ps.setString(2, email);
            ps.setString(3, phone);
            ps.executeUpdate();
            System.out.println("✅ Member registered successfully!");
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // View all members
    public void viewAllMembers() {
        String sql = "SELECT * FROM members";
        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            System.out.println("\n--- All Members ---");
            System.out.printf("%-5s %-20s %-25s %-15s%n", "ID", "Name", "Email", "Phone");
            System.out.println("-".repeat(70));
            while (rs.next()) {
                System.out.printf("%-5d %-20s %-25s %-15s%n",
                        rs.getInt("member_id"),
                        rs.getString("name"),
                        rs.getString("email"),
                        rs.getString("phone"));
            }
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}