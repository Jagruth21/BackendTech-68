package com.dao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import com.model.Patient;
import com.utility.DBConnection;
public class PatientDAO {

	public boolean addPatient(Patient patient) {
		boolean status = false;
		try {
			Connection con = DBConnection.getConnection();
			String query = "INSERT INTO patient(patient_name,contact_number,age,gender,disease,ward_type,floor_no,block_name,smart_bed_id,status) "
					+ "VALUES(?,?,?,?,?,?,?,?,?,'Admitted')";
			PreparedStatement ps = con.prepareStatement(query);
			ps.setString(1, patient.getPatientName());
			ps.setString(2, patient.getContactNumber());
			ps.setInt(3, patient.getAge());
			ps.setString(4, patient.getGender());
			ps.setString(5, patient.getDisease());
			ps.setString(6, patient.getWardType());
			ps.setInt(7, patient.getFloorNo());
			ps.setString(8, patient.getBlockName());
			ps.setString(9, patient.getSmartBedId());
			int row = ps.executeUpdate();
			if (row > 0) {
				status = true;
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return status;
	}

	// NEW - used to detect a returning patient by their unique contact number
	public Patient findByContactNumber(String contactNumber) {
		Patient patient = null;
		try {
			Connection con = DBConnection.getConnection();
			String query = "SELECT * FROM patient WHERE contact_number=?";
			PreparedStatement ps = con.prepareStatement(query);
			ps.setString(1, contactNumber);
			ResultSet rs = ps.executeQuery();
			if (rs.next()) {
				patient = mapRow(rs);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return patient;
	}

	// NEW - re-admission: same patient identity (patient_id) keeps their record,
	// only the bed/ward allocation and clinical details for this visit change.
	public boolean readmitPatient(int patientId, Patient patient) {
		boolean status = false;
		try {
			Connection con = DBConnection.getConnection();
			String query = "UPDATE patient SET age=?, gender=?, disease=?, ward_type=?, floor_no=?, "
					+ "block_name=?, smart_bed_id=?, status='Admitted' WHERE patient_id=?";
			PreparedStatement ps = con.prepareStatement(query);
			ps.setInt(1, patient.getAge());
			ps.setString(2, patient.getGender());
			ps.setString(3, patient.getDisease());
			ps.setString(4, patient.getWardType());
			ps.setInt(5, patient.getFloorNo());
			ps.setString(6, patient.getBlockName());
			ps.setString(7, patient.getSmartBedId());
			ps.setInt(8, patientId);
			int row = ps.executeUpdate();
			if (row > 0) {
				status = true;
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return status;
	}

	// NEW - admin: list every patient record
	public List<Patient> getAllPatients() {
		List<Patient> list = new ArrayList<>();
		try {
			Connection con = DBConnection.getConnection();
			String query = "SELECT * FROM patient ORDER BY patient_id DESC";
			PreparedStatement ps = con.prepareStatement(query);
			ResultSet rs = ps.executeQuery();
			while (rs.next()) {
				list.add(mapRow(rs));
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return list;
	}

	// NEW - admin: patients currently admitted in a given ward (used by the "no bed available" discharge flow)
	public List<Patient> getPatientsByWardAndStatus(String wardType, String status) {
		List<Patient> list = new ArrayList<>();
		try {
			Connection con = DBConnection.getConnection();
			String query = "SELECT * FROM patient WHERE ward_type=? AND status=?";
			PreparedStatement ps = con.prepareStatement(query);
			ps.setString(1, wardType);
			ps.setString(2, status);
			ResultSet rs = ps.executeQuery();
			while (rs.next()) {
				list.add(mapRow(rs));
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return list;
	}

	public Patient getPatientById(int patientId) {
		Patient patient = null;
		try {
			Connection con = DBConnection.getConnection();
			String query = "SELECT * FROM patient WHERE patient_id=?";
			PreparedStatement ps = con.prepareStatement(query);
			ps.setInt(1, patientId);
			ResultSet rs = ps.executeQuery();
			if (rs.next()) {
				patient = mapRow(rs);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return patient;
	}

	// NEW - admin: full edit of patient details (does not touch bed allocation)
	public boolean updatePatient(Patient patient) {
		boolean status = false;
		try {
			Connection con = DBConnection.getConnection();
			String query = "UPDATE patient SET patient_name=?, contact_number=?, age=?, gender=?, disease=? WHERE patient_id=?";
			PreparedStatement ps = con.prepareStatement(query);
			ps.setString(1, patient.getPatientName());
			ps.setString(2, patient.getContactNumber());
			ps.setInt(3, patient.getAge());
			ps.setString(4, patient.getGender());
			ps.setString(5, patient.getDisease());
			ps.setInt(6, patient.getPatientId());
			int row = ps.executeUpdate();
			if (row > 0) {
				status = true;
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return status;
	}

	// NEW - admin: permanently remove a patient record
	public boolean deletePatient(int patientId) {
		boolean status = false;
		try {
			Connection con = DBConnection.getConnection();
			String query = "DELETE FROM patient WHERE patient_id=?";
			PreparedStatement ps = con.prepareStatement(query);
			ps.setInt(1, patientId);
			int row = ps.executeUpdate();
			if (row > 0) {
				status = true;
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return status;
	}

	// NEW - discharge: mark patient as Discharged (record stays in the system for history)
	public boolean dischargePatient(int patientId) {
		boolean status = false;
		try {
			Connection con = DBConnection.getConnection();
			String query = "UPDATE patient SET status='Discharged' WHERE patient_id=?";
			PreparedStatement ps = con.prepareStatement(query);
			ps.setInt(1, patientId);
			int row = ps.executeUpdate();
			if (row > 0) {
				status = true;
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return status;
	}

	public Patient searchPatientByBedId(String bedId) {
		Patient patient = null;
		try {
			Connection con = DBConnection.getConnection();
			String query = "SELECT * FROM patient WHERE smart_bed_id=? AND status='Admitted'";
			PreparedStatement ps = con.prepareStatement(query);
			ps.setString(1, bedId);
			ResultSet rs = ps.executeQuery();
			if (rs.next()) {
				patient = mapRow(rs);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return patient;
	}

	private Patient mapRow(ResultSet rs) throws Exception {
		Patient patient = new Patient();
		patient.setPatientId(rs.getInt("patient_id"));
		patient.setPatientName(rs.getString("patient_name"));
		patient.setContactNumber(rs.getString("contact_number"));
		patient.setAge(rs.getInt("age"));
		patient.setGender(rs.getString("gender"));
		patient.setDisease(rs.getString("disease"));
		patient.setWardType(rs.getString("ward_type"));
		patient.setFloorNo(rs.getInt("floor_no"));
		patient.setBlockName(rs.getString("block_name"));
		patient.setSmartBedId(rs.getString("smart_bed_id"));
		patient.setStatus(rs.getString("status"));
		return patient;
	}
}
