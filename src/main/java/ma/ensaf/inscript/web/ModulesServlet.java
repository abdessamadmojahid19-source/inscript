package ma.ensaf.inscript.web;

import java.io.IOException;
import java.util.List;

import jakarta.inject.Inject;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import ma.ensaf.inscript.dao.ModuleDao;
import ma.ensaf.inscript.model.Filieres;
import ma.ensaf.inscript.model.Module;

@WebServlet({"/modules", "/modules/*"})
public class ModulesServlet extends HttpServlet {

    @Inject
    private ModuleDao moduleDao;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String info = request.getPathInfo();

        if (info == null || info.equals("/")) {
            liste(request, response);
        } else {
            detail(request, response, info.substring(1));
        }
    }

    private void liste(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String filiere = request.getParameter("filiere");
        String ctx = request.getContextPath();
        String chemin = ctx.isEmpty() ? "/" : ctx;

        if ("toutes".equals(filiere)) {
            Cookie c = new Cookie("derniereFiliere", "");
            c.setMaxAge(0);
            c.setPath(chemin);
            c.setHttpOnly(true);
            response.addCookie(c);
            filiere = null;
        } else if (filiere == null || filiere.isEmpty()) {
            filiere = lireCookie(request, "derniereFiliere");
        }

        List<Module> modules;
        if (filiere == null || filiere.isEmpty()) {
            modules = moduleDao.findAll();
        } else if (Filieres.existe(filiere)) {
            modules = moduleDao.findByFiliere(filiere);
            if (request.getParameter("filiere") != null) {
                Cookie c = new Cookie("derniereFiliere", filiere);
                c.setMaxAge(30 * 24 * 3600);
                c.setHttpOnly(true);
                c.setPath(chemin);
                response.addCookie(c);
            }
        } else {
            response.sendError(404, "Filière inconnue : " + filiere);
            return;
        }

        request.setAttribute("titre", "Catalogue des modules");
        request.setAttribute("modules", modules);
        request.setAttribute("filiereActive",
                filiere == null || filiere.isEmpty() ? "toutes" : filiere);
        // l'attribut "message" éventuel (posé par RechercheServlet) reste visible de la vue
        request.getRequestDispatcher("/WEB-INF/vues/modules.jsp").forward(request, response);
    }

    private void detail(HttpServletRequest request, HttpServletResponse response,
                        String code) throws ServletException, IOException {
        Module m = moduleDao.findByCode(code);
        if (m == null) {
            response.sendError(404, "Module inconnu : " + code);
            return;
        }
        HttpSession session = request.getSession(false);
        boolean etudiant = session != null && "etudiant".equals(session.getAttribute("role"));

        request.setAttribute("titre", m.getCode() + " : " + m.getIntitule());
        request.setAttribute("module", m);
        request.setAttribute("etudiantConnecte", etudiant);
        request.getRequestDispatcher("/WEB-INF/vues/module.jsp").forward(request, response);
    }

    private String lireCookie(HttpServletRequest request, String nom) {
        Cookie[] cookies = request.getCookies();
        if (cookies != null) {
            for (Cookie c : cookies) {
                if (nom.equals(c.getName())) return c.getValue();
            }
        }
        return null;
    }
}