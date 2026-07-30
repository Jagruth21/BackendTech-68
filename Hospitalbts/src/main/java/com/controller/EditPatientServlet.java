package com.controller;
import java.io.IOException;
import com.dao.PatientDAO;
import com.model.Patient;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
@WebServlet("/editPatient")
public class EditPatientServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request,
                        HttpServletResponse response)
            throws ServletException, IOException {
        try {
            int patientId = Integer.parseInt(request.getParameter("patientId"));
            PatientDAO dao = new PatientDAO();
            Patient patient = dao.getPatientById(patientId);
            if (patient != null) {
                request.setAttribute("patient", patient);
                request.getRequestDispatcher("editPatient.jsp").forward(request, response);
            } else {
                response.sendRedirect("error.jsp");
            }
        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("error.jsp");
        }
    }

    protected void doPost(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {
        try {
            Patient patient = new Patient();
            patient.setPatientId(Integer.parseInt(request.getParameter("patientId")));
            patient.setPatientName(request.getParameter("patientName"));
            patient.setContactNumber(request.getParameter("contactNumber"));
            patient.setAge(Integer.parseInt(request.getParameter("age")));
            patient.setGender(request.getParameter("gender"));
            patient.setDisease(request.getParameter("disease"));

            PatientDAO dao = new PatientDAO();
            boolean status = dao.updatePatient(patient);

            if (status) {
                response.sendRedirect("viewPatients");
            } else {
                response.sendRedirect("error.jsp");
            }
        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("error.jsp");
        }
    }
}
