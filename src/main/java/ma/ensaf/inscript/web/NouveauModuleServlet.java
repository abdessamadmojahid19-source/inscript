package ma.ensaf.inscript.web;

import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.Map;

import jakarta.inject.Inject;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import ma.ensaf.inscript.dao.ModuleDao;
import ma.ensaf.inscript.model.Filieres;
import ma.ensaf.inscript.model.Module;

@WebServlet("/admin/modules/nouveau")
public class NouveauModuleServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Inject
    private ModuleDao moduleDao;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        afficherFormulaire(request, response, valeursVides(), Map.of());
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        Map<String, String> valeurs = new LinkedHashMap<>();
        valeurs.put("code", nettoyer(request.getParameter("code")));
        valeurs.put("intitule", nettoyer(request.getParameter("intitule")));
        valeurs.put("filiere", nettoyer(request.getParameter("filiere")));
        valeurs.put("semestre", nettoyer(request.getParameter("semestre")));
        valeurs.put("places", nettoyer(request.getParameter("places")));

        Map<String, String> erreurs = new LinkedHashMap<>();
        String code = valeurs.get("code");
        String intitule = valeurs.get("intitule");
        String filiere = valeurs.get("filiere");
        String semestreTexte = valeurs.get("semestre");
        String placesTexte = valeurs.get("places");

        if (!code.matches("^[A-Z][0-9]{3}$")) {
            erreurs.put("code", "Le code doit contenir une majuscule suivie de trois chiffres (ex. M299).");
        } else if (moduleDao.findByCode(code) != null) {
            erreurs.put("code", "Ce code existe déjà.");
        }
        if (intitule.isBlank()) erreurs.put("intitule", "L'intitulé est obligatoire.");
        if (!Filieres.existe(filiere)) erreurs.put("filiere", "La filière doit être GI ou GM.");

        Integer semestre = entier(semestreTexte);
        if (semestre == null || semestre < 1 || semestre > 10) {
            erreurs.put("semestre", "Le semestre doit être un entier compris entre 1 et 10.");
        }
        Integer places = entier(placesTexte);
        if (places == null || places < 0) {
            erreurs.put("places", "Le nombre de places doit être un entier positif ou nul.");
        }

        if (!erreurs.isEmpty()) {
            afficherFormulaire(request, response, valeurs, erreurs);
            return;
        }

        moduleDao.save(new Module(code, intitule, filiere, semestre, places));
        response.sendRedirect(request.getContextPath() + "/modules/" + code);
        return;
    }

    private void afficherFormulaire(HttpServletRequest request, HttpServletResponse response,
                                    Map<String, String> valeurs, Map<String, String> erreurs) throws ServletException, IOException {
        request.setAttribute("titre", "Créer un nouveau module");
        request.setAttribute("valeurs", valeurs);
        request.setAttribute("erreurs", erreurs);
        request.getRequestDispatcher("/WEB-INF/vues/formulaire-module.jsp").forward(request, response);
    }

    private Map<String, String> valeursVides() {
        Map<String, String> valeurs = new LinkedHashMap<>();
        valeurs.put("code", ""); valeurs.put("intitule", ""); valeurs.put("filiere", "");
        valeurs.put("semestre", ""); valeurs.put("places", "");
        return valeurs;
    }

    private String nettoyer(String valeur) {
        return valeur == null ? "" : valeur.trim();
    }

    private Integer entier(String valeur) {
        try {
            if (valeur == null || valeur.isBlank()) return null;
            return Integer.valueOf(valeur);
        } catch (NumberFormatException e) {
            return null;
        }
    }
}