package dao;
import model.Citizen;
import util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
public class CitizenDAO {
	 public void addCitizen(Citizen citizen) {
	        String sql = "INSERT INTO citizens (name, address, phone) VALUES (?, ?, ?)";
	        try (Connection conn = DBConnection.getConnection();
	             PreparedStatement stmt = conn.prepareStatement(sql)) {
	            stmt.setString(1, citizen.getName());
	            stmt.setString(2, citizen.getAddress());
	            stmt.setString(3, citizen.getPhone());
	            stmt.executeUpdate();
	        } catch (SQLException e) {
	            e.printStackTrace();
	        }
	    }

	    public List<Citizen> getAllCitizens() {
	        List<Citizen> citizens = new ArrayList<>();
	        String sql = "SELECT * FROM citizens";
	        try (Connection conn = DBConnection.getConnection();
	             Statement stmt = conn.createStatement();
	             ResultSet rs = stmt.executeQuery(sql)) {
	            while (rs.next()) {
	                Citizen c = new Citizen();
	                c.setId(rs.getInt("id"));
	                c.setName(rs.getString("name"));
	                c.setAddress(rs.getString("address"));
	                c.setPhone(rs.getString("phone"));
	                citizens.add(c);
	            }
	        } catch (SQLException e) {
	            e.printStackTrace();
	        }
	        return citizens;
	    }
}
