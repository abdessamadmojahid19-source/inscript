package ma.ensaf.inscript.web;

import java.io.IOException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import ma.ensaf.inscript.dao.ModuleDao;
import ma.ensaf.inscript.model.Donnees;

@WebServlet("/admin/modules/supprimer")
public class SupprimerModuleServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws IOException {
        Donnees donnees = (Donnees) getServletContext().getAttribute("donnees");
        ModuleDao dao = (ModuleDao) getServletContext().getAttribute("moduleDao");
        String code = request.getParameter("code");

        if (!donnees.inscritsA(code).isEmpty()) {
            request.getSession().setAttribute("flash",
                    code + " a des inscrits : suppression refusée");
        } else {
            dao.delete(code);
        }
        response.sendRedirect(request.getContextPath() + "/admin/inscrits");
        return;
    }
}