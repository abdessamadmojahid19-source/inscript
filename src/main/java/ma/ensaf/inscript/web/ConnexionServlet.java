package ma.ensaf.inscript.web;

import java.io.IOException;

import jakarta.inject.Inject;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import ma.ensaf.inscript.model.Etudiant;
import ma.ensaf.inscript.service.InscriptionService;

@WebServlet("/connexion")
public class ConnexionServlet extends HttpServlet {

    @Inject
    private InscriptionService service;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        formulaire(request, response, null);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        String identifiant = request.getParameter("identifiant");
        String motDePasse = request.getParameter("motDePasse");
        String ctx = request.getContextPath();

        // Le compte admin reste vérifié ici ; son mot de passe est dans web.xml.
        if ("admin".equals(identifiant) && motDePasse != null
                && motDePasse.equals(getServletContext().getInitParameter("admin.motDePasse"))) {
            HttpSession session = nouvelleSession(request);
            session.setAttribute("role", "admin");
            response.sendRedirect(ctx + "/modules");
            return;
        }

        Etudiant etudiant = (identifiant == null || motDePasse == null)
                ? null : service.authentifier(identifiant, motDePasse);
        if (etudiant != null) {
            HttpSession session = nouvelleSession(request);
            session.setAttribute("cne", etudiant.getCne());
            session.setAttribute("role", "etudiant");
            response.sendRedirect(ctx + "/etudiant/dossier");
            return;
        }

        formulaire(request, response, "CNE ou mot de passe incorrect");
    }

    private HttpSession nouvelleSession(HttpServletRequest request) {
        HttpSession ancienne = request.getSession(false);
        if (ancienne != null) ancienne.invalidate();
        HttpSession session = request.getSession(true);
        request.changeSessionId();
        return session;
    }

    private void formulaire(HttpServletRequest request, HttpServletResponse response,
                            String erreur) throws ServletException, IOException {
        request.setAttribute("titre", "Connexion");
        request.setAttribute("erreur", erreur);
        request.getRequestDispatcher("/WEB-INF/vues/connexion.jsp").forward(request, response);
    }
}