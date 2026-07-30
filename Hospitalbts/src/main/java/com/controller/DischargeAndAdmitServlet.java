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
import jakarta.servlet.http.HttpSession;
@WebServlet("/dischargeAndAdmit")
public class DischargeAndAdmitServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {
        try {
            int patientIdToDischarge = Integer.parseInt(request.getParameter("patientIdToDischarge"));

            HttpSession session = request.getSession(false);
            Patient pending = (session != null) ? (Patient) session.getAttribute("pendingPatient") : null;

            if (pending == null) {
                // Session expired or user navigated here directly - nothing to admit
                response.sendRedirect("error.jsp");
                return;
            }

            PatientDAO patientDAO = new PatientDAO();
            BedDAO bedDAO = new BedDAO();

            Patient outgoing = patientDAO.getPatientById(patientIdToDischarge);
            if (outgoing == null) {
                response.sendRedirect("error.jsp");
                return;
            }

            // 1. Discharge the existing patient and free their bed
            patientDAO.dischargePatient(patientIdToDischarge);
            bedDAO.releaseBed(outgoing.getSmartBedId());

            // 2. Allocate that freed bed straight to the pending patient
            String freedBedId = outgoing.getSmartBedId();
            pending.setSmartBedId(freedBedId);

            Patient existing = (pending.getContactNumber() != null && !pending.getContactNumber().isEmpty())
                    ? patientDAO.findByContactNumber(pending.getContactNumber())
                    : null;

            boolean status;
            if (existing != null) {
                status = patientDAO.readmitPatient(existing.getPatientId(), pending);
            } else {
                status = patientDAO.addPatient(pending);
            }

            session.removeAttribute("pendingPatient");

            if (status) {
                bedDAO.allocateBed(freedBedId);
                request.setAttribute("allocatedBedId", freedBedId);
                request.setAttribute("patientName", pending.getPatientName());
                request.getRequestDispatcher("success.jsp").forward(request, response);
            } else {
                response.sendRedirect("error.jsp");
            }
        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("error.jsp");
        }
    }
}
