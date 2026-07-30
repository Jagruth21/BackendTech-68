package com.dao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import com.model.Admin;
import com.utility.DBConnection;
public class AdminDAO {

    public boolean validateAdmin(String username, String password) {
        boolean status = false;
        try {
            Connection con = DBConnection.getConnection();
            String query = "SELECT * FROM admin WHERE username=? AND password=?";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, username);
            ps.setString(2, password);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                status = true;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return status;
    }

    public boolean registerAdmin(Admin admin) {
        boolean status = false;
        try {
            Connection con = DBConnection.getConnection();
            String query = "INSERT INTO admin(username,password) VALUES(?,?)";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, admin.getUsername());
            ps.setString(2, admin.getPassword());
            int row = ps.executeUpdate();
            if (row > 0) {
                status = true;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return status;
    }

    public boolean isAdminUsernameTaken(String username) {
        boolean taken = false;
        try {
            Connection con = DBConnection.getConnection();
            String query = "SELECT admin_id FROM admin WHERE username=?";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, username);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                taken = true;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return taken;
    }
}
