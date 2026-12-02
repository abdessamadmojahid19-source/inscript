package ma.ensaf.inscript.web;

import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;
import jakarta.servlet.annotation.WebListener;
import ma.ensaf.inscript.dao.ModuleDao;
import ma.ensaf.inscript.dao.ModuleDaoJdbc;
import ma.ensaf.inscript.model.Donnees;

@WebListener
public class DemarrageListener implements ServletContextListener {

    @Override
    public void contextInitialized(ServletContextEvent sce) {
        ServletContext ctx = sce.getServletContext();

        // 1. Load the MySQL driver
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new IllegalStateException("Pilote MySQL introuvable dans WEB-INF/lib", e);
        }

        // 2. Create ONE dao from the web.xml settings
        ModuleDao dao = new ModuleDaoJdbc(
                ctx.getInitParameter("db.url"),
                ctx.getInitParameter("db.utilisateur"),
                ctx.getInitParameter("db.motDePasse"));

        // 3. Create Donnees with the dao
        Donnees donnees = new Donnees(dao);
        String delai = ctx.getInitParameter("delaiVerificationMs");

        int delaiMs = (delai != null)
                ? Integer.parseInt(delai)
                : 5000;

        donnees.setDelaiVerificationMs(delaiMs);
        // 4. Share both in the context
        ctx.setAttribute("moduleDao", dao);
        ctx.setAttribute("donnees", donnees);

        System.out.println(">>> Inscript'ENSA demarree : " + donnees.modules().size() + " modules");
    }
}
