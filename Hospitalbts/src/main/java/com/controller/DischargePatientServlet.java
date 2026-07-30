package com.controller;
import java.io.IOException;
import com.dao.BedDAO;
import com.dao.PatientDAO;
import com.model.Patient;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
@WebServlet("/dischargePatient")
public class DischargePatientServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {
        try {
            int patientId = Integer.parseInt(request.getParameter("patientId"));
            PatientDAO patientDAO = new PatientDAO();
            BedDAO bedDAO = new BedDAO();

            Patient patient = patientDAO.getPatientById(patientId);
            if (patient != null) {
                patientDAO.dischargePatient(patientId);
                bedDAO.releaseBed(patient.getSmartBedId());
            }
            response.sendRedirect("viewPatients");
        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("error.jsp");
        }
    }
}
