package ma.ensaf.inscript.web;

import java.io.IOException;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

import jakarta.inject.Inject;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import ma.ensaf.inscript.dao.ModuleDao;
import ma.ensaf.inscript.model.Etudiant;
import ma.ensaf.inscript.model.Module;
import ma.ensaf.inscript.service.InscriptionService;

@WebServlet("/etudiant/dossier")
public class DossierServlet extends HttpServlet {

    @Inject
    private ModuleDao moduleDao;

    @Inject
    private InscriptionService service;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("cne") == null) {
            response.sendRedirect(request.getContextPath() + "/connexion");
            return;
        }
        String cne = (String) session.getAttribute("cne");          // R6 : son propre dossier
        Etudiant etudiant = service.etudiant(cne);
        if (etudiant == null) {             // étudiant supprimé de la base depuis la connexion
            session.invalidate();
            response.sendRedirect(request.getContextPath() + "/connexion");
            return;
        }

        // message flash : lu une fois, puis effacé
        String flash = (String) session.getAttribute("flash");
        session.removeAttribute("flash");

        // les semestres proposés dans la filière de l'étudiant, sans doublon
        List<Integer> semestres = moduleDao.findByFiliere(etudiant.getFiliere()).stream()
                .map(Module::getSemestre)
                .distinct()
                .sorted()
                .toList();

        @SuppressWarnings("unchecked")
        List<String> panier = (List<String>) session.getAttribute("panier");
        AtomicInteger connectes = (AtomicInteger) getServletContext().getAttribute("connectes");

        request.setAttribute("titre", "Mon dossier");
        request.setAttribute("etudiant", etudiant);
        request.setAttribute("inscriptions", service.inscriptionsDe(cne));
        request.setAttribute("semestres", semestres);
        request.setAttribute("flash", flash);
        request.setAttribute("nombrePanier", panier == null ? 0 : panier.size());
        request.setAttribute("identifiantSession", session.getId());
        request.setAttribute("delaiInactivite", session.getMaxInactiveInterval());
        request.setAttribute("connectes", connectes == null ? "?" : connectes.get());
        request.getRequestDispatcher("/WEB-INF/vues/dossier.jsp").forward(request, response);
    }
}