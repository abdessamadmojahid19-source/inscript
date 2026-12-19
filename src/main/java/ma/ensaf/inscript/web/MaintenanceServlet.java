package ma.ensaf.inscript.web;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/admin/maintenance")
public class MaintenanceServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        boolean actuel = Boolean.TRUE.equals(getServletContext().getAttribute("maintenance"));
        getServletContext().setAttribute("maintenance", !actuel);
        response.sendRedirect(request.getContextPath() + "/admin/inscrits");
    }
}