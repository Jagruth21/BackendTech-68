package com.dao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import com.model.User;
import com.utility.DBConnection;
public class RegisterDAO {

    public boolean registerUser(User user) {
        boolean status = false;
        try {
            Connection con = DBConnection.getConnection();
            String query =
                "INSERT INTO users(fname,lname,username,password) VALUES(?,?,?,?)";
            PreparedStatement ps =
                con.prepareStatement(query);
            ps.setString(1, user.getFname());
            ps.setString(2, user.getLname());
            ps.setString(3, user.getUsername());
            ps.setString(4, user.getPassword());
            int row = ps.executeUpdate();
            if(row > 0) {
                status = true;
            }
        } catch(Exception e) {
            e.printStackTrace();
        }
        return status;
    }

    // NEW - used by RegisterServlet to check if a username is already taken
    public boolean isUsernameTaken(String username) {
        boolean taken = false;
        try {
            Connection con = DBConnection.getConnection();
            String query = "SELECT user_id FROM users WHERE username=?";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, username);
            var rs = ps.executeQuery();
            if(rs.next()) {
                taken = true;
            }
        } catch(Exception e) {
            e.printStackTrace();
        }
        return taken;
    }
}
