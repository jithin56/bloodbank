package com.bloodbank.dao;
import com.bloodbank.model.Donor; import com.bloodbank.util.DBConnection;
import java.sql.*; import java.util.ArrayList; import java.util.List;
public class DonorDAO {
    public void save(Donor donor) {
        String sql = "INSERT INTO donors (user_id, blood_group, contact, address, available) VALUES (?,?,?,?,?)";
        try (Connection conn = DBConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, donor.getUserId()); ps.setString(2, donor.getBloodGroup()); ps.setString(3, donor.getContact());
            ps.setString(4, donor.getAddress()); ps.setBoolean(5, donor.isAvailable());
            ps.executeUpdate(); ResultSet rs = ps.getGeneratedKeys(); if (rs.next()) donor.setId(rs.getInt(1));
        } catch (SQLException e) { e.printStackTrace(); }
    }
    public List<Donor> findAll() {
        List<Donor> list = new ArrayList<>();
        String sql = "SELECT * FROM donors";
        try (Connection conn = DBConnection.getConnection(); Statement st = conn.createStatement(); ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) { Donor d = new Donor(); d.setId(rs.getInt("id")); d.setUserId(rs.getInt("user_id"));
                d.setBloodGroup(rs.getString("blood_group")); d.setContact(rs.getString("contact"));
                d.setAddress(rs.getString("address")); d.setLastDonationDate(rs.getString("last_donation_date"));
                d.setAvailable(rs.getBoolean("available")); list.add(d); }
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }
}
