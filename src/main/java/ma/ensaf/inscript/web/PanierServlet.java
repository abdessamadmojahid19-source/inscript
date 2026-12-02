
package ma.ensaf.inscript.web;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import ma.ensaf.inscript.model.Donnees;
import ma.ensaf.inscript.model.Module;
import ma.ensaf.inscript.model.InscriptionRefusee;

@WebServlet("/etudiant/panier")
public class PanierServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        Donnees donnees = (Donnees) getServletContext()
                .getAttribute("donnees");

        HttpSession session = request.getSession();

        @SuppressWarnings("unchecked")
        List<String> codes =
                (List<String>) session.getAttribute("panier");

        List<Module> modules = new ArrayList<>();

        if (codes != null) {
            for (String code : codes) {
                Module m = donnees.module(code);
                if (m != null) {
                    modules.add(m);
                }
            }
        }

        request.setAttribute("titre", "Mon panier");
        request.setAttribute("modules", modules);

        request.getRequestDispatcher(
                "/WEB-INF/vues/panier.jsp"
        ).forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        Donnees donnees = (Donnees) getServletContext()
                .getAttribute("donnees");

        HttpSession session = request.getSession();

        String action = request.getParameter("action");
        String code = request.getParameter("code");

        @SuppressWarnings("unchecked")
        List<String> codes =
                (List<String>) session.getAttribute("panier");

        if (codes == null) {
            codes = new ArrayList<>();
            session.setAttribute("panier", codes);
        }

        String cne = (String) session.getAttribute("cne");

        if (cne == null) {
            response.sendRedirect(
                    request.getContextPath() + "/connexion");
            return;
        }

        if ("ajouter".equals(action)) {

            if (code != null && !codes.contains(code)) {
                codes.add(code);
            }

            session.setAttribute("flash",
                    "Module ajouté au panier.");

        } else if ("retirer".equals(action)) {

            codes.remove(code);

            session.setAttribute("flash",
                    "Module retiré du panier.");

        } else if ("valider".equals(action)) {

            try {
                for (String moduleCode : new ArrayList<>(codes)) {
                    donnees.inscrire(cne, moduleCode);
                }

                codes.clear();

                session.setAttribute("flash",
                        "Inscription(s) effectuée(s) avec succès.");

            } catch (InscriptionRefusee e) {

                session.setAttribute("flash", e.getMessage());
            }

        }

        response.sendRedirect(
                request.getContextPath() + "/etudiant/panier");
    }
}
