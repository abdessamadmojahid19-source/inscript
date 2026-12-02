package ma.ensaf.inscript.web;

import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.Map;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import ma.ensaf.inscript.dao.ModuleDao;
import ma.ensaf.inscript.model.Donnees;
import ma.ensaf.inscript.model.Module;

@WebServlet("/admin/modules/nouveau")
public class NouveauModuleServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setAttribute("titre", "Nouveau module");
        request.getRequestDispatcher("/WEB-INF/vues/formulaire-module.jsp").forward(request, response);
        return;
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        Donnees donnees = (Donnees) getServletContext().getAttribute("donnees");
        ModuleDao dao = (ModuleDao) getServletContext().getAttribute("moduleDao");

        String code = texte(request, "code");
        String intitule = texte(request, "intitule");
        String filiere = texte(request, "filiere");
        Integer semestre = entier(texte(request, "semestre"));
        Integer places = entier(texte(request, "places"));

        Map<String, String> erreurs = new LinkedHashMap<>();
        if (!code.matches("[A-Z][0-9]{3}")) {
            erreurs.put("code", "Une lettre majuscule suivie de trois chiffres");
        } else if (dao.findByCode(code) != null) {
            erreurs.put("code", "Ce code existe déjà");
        }
        if (intitule.isEmpty()) {
            erreurs.put("intitule", "L'intitulé est obligatoire");
        }
        if (!donnees.filiereExiste(filiere)) {
            erreurs.put("filiere", "La filière doit être GI ou GM");
        }
        if (semestre == null || semestre < 1 || semestre > 10) {
            erreurs.put("semestre", "Le semestre doit être compris entre 1 et 10");
        }
        if (places == null || places < 0) {
            erreurs.put("places", "Le nombre de places doit être supérieur ou égal à 0");
        }

        if (!erreurs.isEmpty()) {                     // formulaire réaffiché, pas de redirection
            request.setAttribute("titre", "Nouveau module");
            request.setAttribute("erreurs", erreurs);
            request.getRequestDispatcher("/WEB-INF/vues/formulaire-module.jsp")
                    .forward(request, response);
            return;
        }
        dao.save(new Module(code, intitule, filiere, semestre, places));
        response.sendRedirect(request.getContextPath() + "/modules/" + code);
        return;
    }

    private static String texte(HttpServletRequest request, String nom) {
        String v = request.getParameter(nom);
        return v == null ? "" : v.trim();
    }

    private static Integer entier(String s) {
        try { return Integer.valueOf(s); } catch (NumberFormatException e) { return null; }
    }
}