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
@WebServlet("/addPatient")
public class AddPatientServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {
        try {
            String patientName = request.getParameter("patientName");
            String contactNumber = request.getParameter("contactNumber");
            int age = Integer.parseInt(
                    request.getParameter("age"));
            String gender = request.getParameter("gender");
            String disease = request.getParameter("disease");
            String wardType = request.getParameter("wardType");
            int floorNo = Integer.parseInt(
                    request.getParameter("floorNo"));
            String blockName =
                    request.getParameter("blockName");

            BedDAO bedDAO = new BedDAO();
            PatientDAO patientDAO = new PatientDAO();

            String bedId = bedDAO.getAvailableBed(wardType);

            if (bedId == null) {
                // NEW - no free bed in this ward: send the details to the
                // "discharge a patient to free a bed" screen instead of failing outright.
                HttpSession session = request.getSession();
                Patient pending = new Patient();
                pending.setPatientName(patientName);
                pending.setContactNumber(contactNumber);
                pending.setAge(age);
                pending.setGender(gender);
                pending.setDisease(disease);
                pending.setWardType(wardType);
                pending.setFloorNo(floorNo);
                pending.setBlockName(blockName);
                session.setAttribute("pendingPatient", pending);
                response.sendRedirect("noBedAvailable.jsp?wardType=" + wardType);
                return;
            }

            Patient patient = new Patient();
            patient.setPatientName(patientName);
            patient.setContactNumber(contactNumber);
            patient.setAge(age);
            patient.setGender(gender);
            patient.setDisease(disease);
            patient.setWardType(wardType);
            patient.setFloorNo(floorNo);
            patient.setBlockName(blockName);
            patient.setSmartBedId(bedId);

            // NEW - re-admission check: same contact number = same patient identity
            Patient existing = (contactNumber != null && !contactNumber.isEmpty())
                    ? patientDAO.findByContactNumber(contactNumber)
                    : null;

            boolean status;
            if (existing != null) {
                // Free their previous bed (if it's still marked occupied) then move them to the new one
                if (existing.getSmartBedId() != null && !existing.getSmartBedId().equals(bedId)) {
                    bedDAO.releaseBed(existing.getSmartBedId());
                }
                status = patientDAO.readmitPatient(existing.getPatientId(), patient);
                if (status) {
                    patient.setPatientId(existing.getPatientId());
                }
            } else {
                status = patientDAO.addPatient(patient);
            }

            if (status) {
                bedDAO.allocateBed(bedId);
                request.setAttribute("allocatedBedId", bedId);
                request.setAttribute("patientName", patientName);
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
