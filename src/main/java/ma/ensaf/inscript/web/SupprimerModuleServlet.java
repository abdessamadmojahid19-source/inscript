package ma.ensaf.inscript.web;

import java.io.IOException;

import jakarta.inject.Inject;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import ma.ensaf.inscript.dao.ModuleDao;
import ma.ensaf.inscript.service.InscriptionService;

@WebServlet("/admin/modules/supprimer")
public class SupprimerModuleServlet extends HttpServlet {

    @Inject
    private ModuleDao moduleDao;

    @Inject
    private InscriptionService service;

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        String code = request.getParameter("code");

        String flash;
        if (code == null || moduleDao.findByCode(code) == null) {
            flash = "Module inconnu : " + code;
        } else if (!service.inscritsA(code).isEmpty()) {
            flash = code + " a des inscrits : suppression refusée";
        } else {
            moduleDao.delete(code);
            flash = code + " supprimé";
        }
        request.getSession().setAttribute("flash", flash);
        response.sendRedirect(request.getContextPath() + "/admin/inscrits");
    }
}