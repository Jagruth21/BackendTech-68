package com.controller;
import java.io.IOException;
import com.dao.BedDAO;
import com.model.Patient;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
@WebServlet("/searchBed")
public class SearchBedServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
                          throws ServletException, IOException {
        String bedId =
                request.getParameter("bedId");
        BedDAO dao =
                new BedDAO();
        Patient patient =
                dao.searchPatientByBedId(
                        bedId);
        if(patient != null) {
            request.setAttribute(
                    "patient",
                    patient);
            request.getRequestDispatcher(
                    "patientDetails.jsp")
                    .forward(request,
                             response);
        } else {
            response.sendRedirect(
                    "error.jsp");
        }
    }
}
