package ma.ensaf.inscript.web;

import java.io.IOException;
import java.util.List;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import ma.ensaf.inscript.model.Donnees;
import ma.ensaf.inscript.model.Module;

@WebServlet({"/modules", "/modules/*"})
public class ModulesServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        Donnees donnees = (Donnees) getServletContext().getAttribute("donnees");
        String info = request.getPathInfo();

        if (info == null || info.equals("/")) {
            liste(request, response, donnees);
        } else {
            detail(request, response, donnees, info.substring(1));
        }
    }

    private void liste(HttpServletRequest request, HttpServletResponse response,
                       Donnees donnees) throws ServletException, IOException {

        String filiere = request.getParameter("filiere");
        List<Module> modules;

        if (filiere == null) {
            modules = donnees.modules();
        } else if (filiere.equals("GI") || filiere.equals("GM")) {
            modules = donnees.modulesDe(filiere);
        } else {
            response.sendError(404, "Filière inconnue : " + filiere);
            return;
        }

        request.setAttribute("titre",
                "Catalogue des modules" + (filiere == null ? "" : " " + filiere));
        request.setAttribute("modules", modules);
        // "message" est déjà un attribut de requête si RechercheServlet l'a posé :
        // la vue le lit directement avec ${message}
        request.getRequestDispatcher("/WEB-INF/vues/modules.jsp").forward(request, response);
        return;
    }

    private void detail(HttpServletRequest request, HttpServletResponse response,
                        Donnees donnees, String code) throws ServletException, IOException {

        Module m = donnees.module(code);
        if (m == null) {
            response.sendError(404, "Module inconnu : " + code);
            return;
        }

        request.setAttribute("titre", m.getCode() + " - " + m.getIntitule());
        request.setAttribute("module", m);
        request.getRequestDispatcher("/WEB-INF/vues/module.jsp").forward(request, response);
        return;
    }
}