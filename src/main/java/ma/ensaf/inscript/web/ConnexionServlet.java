package ma.ensaf.inscript.web;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import ma.ensaf.inscript.model.Donnees;
import ma.ensaf.inscript.model.Etudiant;

@WebServlet("/connexion")
public class ConnexionServlet extends HttpServlet {


    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setAttribute("titre", "Connexion");
        request.getRequestDispatcher("/WEB-INF/vues/connexion.jsp").forward(request, response);
        return;    }

    private HttpSession nouvelleSession(HttpServletRequest request) {
        HttpSession s = request.getSession();
        request.changeSessionId();
        return s;
    }


    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        String identifiant = request.getParameter("identifiant");
        String motDePasse = request.getParameter("motDePasse");

        Donnees donnees = (Donnees) getServletContext()
                .getAttribute("donnees");

        // 1. Administrator authentication
        if (donnees.estAdmin(identifiant, motDePasse)) {

            HttpSession session = nouvelleSession(request);
            session.setAttribute("role", "admin");

            response.sendRedirect(
                    request.getContextPath() + "/modules"
            );
            return;
        }

        // 2. Student authentication
        Etudiant etudiant = donnees.connecter(identifiant, motDePasse);

        if (etudiant != null) {

            HttpSession session = nouvelleSession(request);
            session.setAttribute("cne", etudiant.getCne());
            session.setAttribute("role", "etudiant");

            response.sendRedirect(
                    request.getContextPath() + "/modules"
            );
            return;
        }

        // 3. Authentication failed
        request.setAttribute("titre", "Connexion");
        request.setAttribute("erreur",
                "CNE ou mot de passe incorrect");

        request.getRequestDispatcher(
                "/WEB-INF/vues/connexion.jsp"
        ).forward(request, response);
    }

}