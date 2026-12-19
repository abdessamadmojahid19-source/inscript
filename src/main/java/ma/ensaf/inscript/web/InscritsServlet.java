package ma.ensaf.inscript.web;

import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import jakarta.inject.Inject;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import ma.ensaf.inscript.dao.ModuleDao;
import ma.ensaf.inscript.model.Module;
import ma.ensaf.inscript.service.InscriptionService;

@WebServlet("/admin/inscrits")
public class InscritsServlet extends HttpServlet {

    @Inject
    private ModuleDao moduleDao;

    @Inject
    private InscriptionService service;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String code = request.getParameter("code");

        if (code != null) {
            Module m = moduleDao.findByCode(code);
            if (m == null) {
                response.sendError(404, "Module inconnu : " + code);
                return;
            }
            request.setAttribute("titre", "Inscrits à " + m.getCode());
            request.setAttribute("module", m);
            var inscrits = service.inscritsA(code);
            request.setAttribute("inscrits", inscrits);
            request.setAttribute("nombreInscrits", inscrits.size());
        } else {
            List<Module> modules = moduleDao.findAll();
            Map<String, Integer> nombresInscrits = new LinkedHashMap<>();
            for (Module m : modules) {
                nombresInscrits.put(m.getCode(), service.inscritsA(m.getCode()).size());
            }
            HttpSession session = request.getSession(false);
            if (session != null) {
                request.setAttribute("flash", session.getAttribute("flash"));
                session.removeAttribute("flash");
            }
            request.setAttribute("titre", "Administration");
            request.setAttribute("modules", modules);
            request.setAttribute("nombresInscrits", nombresInscrits);
            request.setAttribute("maintenance",
                    Boolean.TRUE.equals(getServletContext().getAttribute("maintenance")));
        }
        request.getRequestDispatcher("/WEB-INF/vues/inscrits.jsp").forward(request, response);
    }
}