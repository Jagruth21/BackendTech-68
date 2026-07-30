package com.dao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import com.model.Bed;
import com.model.Patient;
import com.utility.DBConnection;
public class BedDAO {
    public String getAvailableBed(String wardType) {
        String bedId = null;
        try {
            Connection con =
                DBConnection.getConnection();
            String query =
                "SELECT smart_bed_id FROM bed WHERE ward_type=? AND status='Available' LIMIT 1";
            PreparedStatement ps =
                con.prepareStatement(query);
            ps.setString(1, wardType);
            ResultSet rs =
                ps.executeQuery();
            if(rs.next()) {
                bedId =
                    rs.getString("smart_bed_id");
            }
        } catch(Exception e) {
            e.printStackTrace();
        }
        return bedId;
    }
    public void allocateBed(String bedId) {
        try {
            Connection con =
                DBConnection.getConnection();
            String query =
                "UPDATE bed SET status='Occupied' WHERE smart_bed_id=?";
            PreparedStatement ps =
                con.prepareStatement(query);
            ps.setString(1, bedId);
            ps.executeUpdate();
        } catch(Exception e) {
            e.printStackTrace();
        }
    }

    // NEW - used on discharge to free up the bed again
    public void releaseBed(String bedId) {
        try {
            Connection con = DBConnection.getConnection();
            String query = "UPDATE bed SET status='Available' WHERE smart_bed_id=?";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, bedId);
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // NEW - full bed list with live status, used by the "View Bed Availability" page
    public List<Bed> getAllBeds() {
        List<Bed> list = new ArrayList<>();
        try {
            Connection con = DBConnection.getConnection();
            String query = "SELECT * FROM bed ORDER BY ward_type, floor_no, block_name";
            PreparedStatement ps = con.prepareStatement(query);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Bed bed = new Bed();
                bed.setBedId(rs.getInt("bed_id"));
                bed.setSmartBedId(rs.getString("smart_bed_id"));
                bed.setWardType(rs.getString("ward_type"));
                bed.setFloorNo(rs.getInt("floor_no"));
                bed.setBlockName(rs.getString("block_name"));
                bed.setStatus(rs.getString("status"));
                list.add(bed);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    public Patient searchPatientByBedId(String bedId) {
        Patient patient = null;
        try {
            Connection con =
                DBConnection.getConnection();
            String query =
                "SELECT * FROM patient WHERE smart_bed_id=?";
            PreparedStatement ps =
                con.prepareStatement(query);
            ps.setString(1, bedId);
            ResultSet rs =
                ps.executeQuery();
            if(rs.next()) {
                patient = new Patient();
                patient.setPatientId(
                    rs.getInt("patient_id"));
                patient.setPatientName(
                    rs.getString("patient_name"));
                patient.setAge(
                    rs.getInt("age"));
                patient.setGender(
                    rs.getString("gender"));
                patient.setDisease(
                    rs.getString("disease"));
                patient.setWardType(
                    rs.getString("ward_type"));
                patient.setFloorNo(
                    rs.getInt("floor_no"));
                patient.setBlockName(
                    rs.getString("block_name"));
                patient.setSmartBedId(
                    rs.getString("smart_bed_id"));
            }
        } catch(Exception e) {
            e.printStackTrace();
        }
        return patient;
    }
}
