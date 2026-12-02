package ma.ensaf.inscript.web;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import ma.ensaf.inscript.model.Donnees;
import ma.ensaf.inscript.model.Module;


public class InscritsServlet extends HttpServlet{
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        Donnees donnees = (Donnees) getServletContext().getAttribute("donnees");
        HttpSession session = request.getSession();
        String code = request.getParameter("code");

        if (code != null) {                                   // inscrits d'un module
            Module module = donnees.module(code);
            if (module == null) {
                response.sendError(404, "Module inconnu : " + code);
                return;
            }
            request.setAttribute("titre", "Inscrits à " + code);
            request.setAttribute("module", module);
            request.setAttribute("inscrits", donnees.inscritsA(code));
        } else {                                              // tableau de tous les modules
            List<Module> modules = donnees.modules();
            Map<String, Integer> nbInscrits = new HashMap<>();
            for (Module m : modules) {
                nbInscrits.put(m.getCode(), donnees.inscritsA(m.getCode()).size());
            }
            request.setAttribute("titre", "Inscrits par module");
            request.setAttribute("modules", modules);
            request.setAttribute("nbInscrits", nbInscrits);
        }
        request.setAttribute("flash", session.getAttribute("flash"));
        session.removeAttribute("flash");
        request.getRequestDispatcher("/WEB-INF/vues/inscrits.jsp").forward(request, response);
        return;
    }
}
