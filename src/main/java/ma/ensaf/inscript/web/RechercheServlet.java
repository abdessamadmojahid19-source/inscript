package ma.ensaf.inscript.web;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

import jakarta.inject.Inject;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import ma.ensaf.inscript.dao.ModuleDao;
import ma.ensaf.inscript.model.Module;

@WebServlet("/recherche")
public class RechercheServlet extends HttpServlet {

    @Inject
    private ModuleDao moduleDao;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String q = request.getParameter("q");

        if (q == null || q.isBlank()) {
            response.sendRedirect(request.getContextPath() + "/modules");
            return;
        }

        String cherche = q.trim().toLowerCase(Locale.ROOT);
        List<Module> trouves = new ArrayList<>();
        for (Module m : moduleDao.findAll()) {
            if (m.getCode().toLowerCase(Locale.ROOT).contains(cherche)
                    || m.getIntitule().toLowerCase(Locale.ROOT).contains(cherche)) {
                trouves.add(m);
            }
        }

        if (trouves.size() == 1) {
            request.getRequestDispatcher("/modules/" + trouves.get(0).getCode())
                    .forward(request, response);
            return;
        }
        if (trouves.isEmpty()) {
            request.setAttribute("message", "Aucun module ne correspond à « " + q + " »");
            request.getRequestDispatcher("/modules").forward(request, response);
            return;
        }

        request.setAttribute("titre", "Résultats pour « " + q + " »");
        request.setAttribute("resultats", trouves);
        request.setAttribute("nombreResultats", trouves.size());
        request.setAttribute("recherche", q);
        request.getRequestDispatcher("/WEB-INF/vues/resultats.jsp").forward(request, response);
    }
}