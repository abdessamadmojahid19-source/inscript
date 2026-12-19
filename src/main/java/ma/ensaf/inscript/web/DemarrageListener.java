package ma.ensaf.inscript.web;

import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;
import jakarta.servlet.annotation.WebListener;

/** Prépare l'état de l'application au démarrage. Les données sont toutes dans MySQL. */
@WebListener
public class DemarrageListener implements ServletContextListener {

    @Override
    public void contextInitialized(ServletContextEvent sce) {
        sce.getServletContext().setAttribute("maintenance", Boolean.FALSE);
        System.out.println(">>> Inscript'ENSA demarree");
    }

    @Override
    public void contextDestroyed(ServletContextEvent sce) {
        System.out.println(">>> Inscript'ENSA arretee");
    }
}