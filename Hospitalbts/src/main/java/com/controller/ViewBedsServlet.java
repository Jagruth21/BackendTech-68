package com.controller;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import com.dao.BedDAO;
import com.model.Bed;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
@WebServlet("/viewBeds")
public class ViewBedsServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request,
                        HttpServletResponse response)
            throws ServletException, IOException {
        BedDAO dao = new BedDAO();
        List<Bed> beds = dao.getAllBeds();

        // Build a quick per-ward available-bed count for the summary cards
        Map<String, Integer> availableCountByWard = new HashMap<>();
        for (Bed bed : beds) {
            if ("Available".equalsIgnoreCase(bed.getStatus())) {
                availableCountByWard.merge(bed.getWardType(), 1, Integer::sum);
            }
        }

        request.setAttribute("beds", beds);
        request.setAttribute("availableCountByWard", availableCountByWard);
        request.getRequestDispatcher("viewBeds.jsp").forward(request, response);
    }
}
