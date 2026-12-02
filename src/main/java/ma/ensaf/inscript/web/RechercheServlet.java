package ma.ensaf.inscript.web;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import ma.ensaf.inscript.model.Donnees;
import ma.ensaf.inscript.model.Module;


@WebServlet("/recherche")
public class RechercheServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        Donnees donnees = (Donnees) getServletContext().getAttribute("donnees");
        String q = request.getParameter("q");
        if (q == null || q.isBlank()) {
            response.sendRedirect(request.getContextPath() + "/modules");
            return;
        }
        String cle = q.trim().toLowerCase();
        List<Module> trouves = donnees.modules().stream()
                .filter(m -> m.getCode().toLowerCase().contains(cle)
                        || m.getIntitule().toLowerCase().contains(cle))
                .toList();

        if (trouves.size() == 1) {
            request.getRequestDispatcher("/modules/" + trouves.get(0).getCode())
                    .forward(request, response);
        } else if (trouves.isEmpty()) {
            request.setAttribute("message", "Aucun module ne correspond à « " + q + " »");
            request.getRequestDispatcher("/modules").forward(request, response);
        } else {
            request.setAttribute("titre", "Résultats de la recherche");
            request.setAttribute("q", q);
            request.setAttribute("modules", trouves);
            request.getRequestDispatcher("/WEB-INF/vues/resultats.jsp").forward(request, response);
        }
        return;
    }
}