package ma.ensaf.inscript.web;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import ma.ensaf.inscript.model.Donnees;

public class DossierServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        Donnees donnees = (Donnees) getServletContext().getAttribute("donnees");
        HttpSession session = request.getSession();
        String cne = (String) session.getAttribute("cne");

        List<?> panier = (List<?>) session.getAttribute("panier");
        request.setAttribute("titre", "Mon dossier");
        request.setAttribute("etudiant", donnees.etudiant(cne));
        request.setAttribute("inscriptions", donnees.inscriptionsDe(cne));
        request.setAttribute("nbPanier", panier == null ? 0 : panier.size());
        request.setAttribute("connectes", getServletContext().getAttribute("connectes"));

        // message flash: affiché une seule fois
        request.setAttribute("flash", session.getAttribute("flash"));
        session.removeAttribute("flash");

        request.getRequestDispatcher("/WEB-INF/vues/dossier.jsp").forward(request, response);
        return;
    }
}
