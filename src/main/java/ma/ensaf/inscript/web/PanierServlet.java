package ma.ensaf.inscript.web;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import jakarta.inject.Inject;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import jakarta.ejb.EJBException;

import ma.ensaf.inscript.dao.ModuleDao;
import ma.ensaf.inscript.model.Module;
import ma.ensaf.inscript.service.InscriptionException;
import ma.ensaf.inscript.service.InscriptionService;

@WebServlet(urlPatterns = "/etudiant/panier", loadOnStartup = 1)
public class PanierServlet extends HttpServlet {

    @Inject
    private ModuleDao moduleDao;

    @Inject
    private InscriptionService service;

    @Override
    public void init() {
        System.out.println(">>> PanierServlet init()");
    }

    @Override
    public void destroy() {
        System.out.println(">>> PanierServlet destroy()");
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("cne") == null) {
            response.sendRedirect(request.getContextPath() + "/connexion");
            return;
        }

        List<Module> modules = new ArrayList<>();
        for (String code : panier(session)) {
            Module m = moduleDao.findByCode(code);
            if (m != null) modules.add(m);
        }

        request.setAttribute("titre", "Mon panier");
        request.setAttribute("modulesPanier", modules);
        request.setAttribute("nombrePanier", modules.size());
        request.getRequestDispatcher("/WEB-INF/vues/panier.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        HttpSession session = request.getSession(false);
        String ctx = request.getContextPath();

        if (session == null || session.getAttribute("cne") == null) {
            response.sendRedirect(ctx + "/connexion");
            return;
        }

        String cne = (String) session.getAttribute("cne");
        String action = request.getParameter("action");
        String code = request.getParameter("code");
        List<String> panier = panier(session);

        if ("ajouter".equals(action) && code != null && moduleDao.findByCode(code) != null
                && !panier.contains(code)) {
            panier.add(code);

        } else if ("retirer".equals(action) && code != null) {
            panier.remove(code);

        } else if ("valider".equals(action)) {
            int validees = 0;
            List<String> refus = new ArrayList<>();
            for (String c : new ArrayList<>(panier)) {
                try {
                    service.inscrire(cne, c);          // un appel = une transaction
                    validees++;
                } catch (InscriptionException e) {
                    refus.add(e.getMessage());
                }
                catch (EJBException e) {
                    if (!Conflits.estConflitDeVersion(e)) throw e;    // une vraie panne reste visible
                    refus.add(c + " vient d'être modifié par une autre inscription : réessayez");
                }
            }
            panier.clear();
            String flash = validees + " inscription(s) validée(s).";
            if (!refus.isEmpty()) flash += " Refusées : " + String.join(" ; ", refus);
            session.setAttribute("flash", flash);
            response.sendRedirect(ctx + "/etudiant/dossier");
            return;
        }
        response.sendRedirect(ctx + "/etudiant/panier");
    }

    @SuppressWarnings("unchecked")
    private List<String> panier(HttpSession session) {
        List<String> panier = (List<String>) session.getAttribute("panier");
        if (panier == null) {
            panier = new ArrayList<>();
            session.setAttribute("panier", panier);
        }
        return panier;
    }
}