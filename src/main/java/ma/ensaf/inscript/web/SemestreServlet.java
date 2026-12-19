package ma.ensaf.inscript.web;

import java.io.IOException;

import jakarta.ejb.EJBException;
import jakarta.inject.Inject;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import ma.ensaf.inscript.service.InscriptionException;
import ma.ensaf.inscript.service.InscriptionService;

/** Inscription à tout un semestre (R4). Protégée par AuthFilter (/etudiant/*). */
@WebServlet("/etudiant/semestre")
public class SemestreServlet extends HttpServlet {

    @Inject
    private InscriptionService service;

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("cne") == null) {
            response.sendRedirect(request.getContextPath() + "/connexion");
            return;
        }
        String cne = (String) session.getAttribute("cne");

        int semestre;
        try {
            semestre = Integer.parseInt(request.getParameter("semestre"));
        } catch (NumberFormatException e) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Semestre invalide");
            return;
        }

        String flash;
        try {
            int nombre = service.inscrireAuSemestre(cne, semestre);     // une seule transaction
            flash = nombre + " inscription(s) au semestre " + semestre;
        } catch (InscriptionException e) {
            flash = e.getMessage();             // R4 : rien n'a été enregistré
        } catch (EJBException e) {
            if (!Conflits.estConflitDeVersion(e)) throw e;
            flash = "Un module du semestre " + semestre
                    + " vient d'être modifié par une autre inscription : réessayez";
        }
        session.setAttribute("flash", flash);
        response.sendRedirect(request.getContextPath() + "/etudiant/dossier");
    }
}