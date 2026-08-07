package com.bloodbank.dao;
import com.bloodbank.model.BloodRequest; import com.bloodbank.util.DBConnection;
import java.sql.*; import java.util.ArrayList; import java.util.List;
public class RequestDAO {
    public void save(BloodRequest req) {
        String sql = "INSERT INTO blood_requests (blood_group, hospital, city, urgency, contact, posted_by, fulfilled) VALUES (?,?,?,?,?,?,?)";
        try (Connection conn = DBConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, req.getBloodGroup()); ps.setString(2, req.getHospital()); ps.setString(3, req.getCity());
            ps.setString(4, req.getUrgency()); ps.setString(5, req.getContact()); ps.setInt(6, req.getPostedBy());
            ps.setBoolean(7, req.isFulfilled()); ps.executeUpdate(); ResultSet rs = ps.getGeneratedKeys(); if (rs.next()) req.setId(rs.getInt(1));
        } catch (SQLException e) { e.printStackTrace(); }
    }
    public List<BloodRequest> findUnfulfilled() {
        List<BloodRequest> list = new ArrayList<>();
        String sql = "SELECT * FROM blood_requests WHERE fulfilled = FALSE ORDER BY posted_date DESC";
        try (Connection conn = DBConnection.getConnection(); Statement st = conn.createStatement(); ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) { BloodRequest r = new BloodRequest(); r.setId(rs.getInt("id"));
                r.setBloodGroup(rs.getString("blood_group")); r.setHospital(rs.getString("hospital"));
                r.setCity(rs.getString("city")); r.setUrgency(rs.getString("urgency"));
                r.setContact(rs.getString("contact")); r.setPostedBy(rs.getInt("posted_by"));
                r.setPostedDate(rs.getString("posted_date")); r.setFulfilled(rs.getBoolean("fulfilled")); list.add(r); }
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }
}
