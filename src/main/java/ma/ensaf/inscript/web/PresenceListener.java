package ma.ensaf.inscript.web;

import java.util.concurrent.atomic.AtomicInteger;

import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;
import jakarta.servlet.annotation.WebListener;
import jakarta.servlet.http.HttpSessionAttributeListener;
import jakarta.servlet.http.HttpSessionBindingEvent;

/** Initialise et maintient le compteur des sessions qui possèdent un attribut cne. */
@WebListener
public class PresenceListener implements ServletContextListener, HttpSessionAttributeListener {

    @Override
    public void contextInitialized(ServletContextEvent event) {
        event.getServletContext().setAttribute("connectes", new AtomicInteger(0));
    }

    @Override
    public void contextDestroyed(ServletContextEvent event) {
        // Le compteur n'a pas de ressource externe à libérer.
    }

    private AtomicInteger compteur(ServletContext context) {
        Object valeur = context.getAttribute("connectes");
        if (valeur instanceof AtomicInteger) {
            return (AtomicInteger) valeur;
        }
        synchronized (context) {
            valeur = context.getAttribute("connectes");
            if (!(valeur instanceof AtomicInteger)) {
                valeur = new AtomicInteger(0);
                context.setAttribute("connectes", valeur);
            }
        }
        return (AtomicInteger) valeur;
    }

    @Override
    public void attributeAdded(HttpSessionBindingEvent event) {
        if ("cne".equals(event.getName())) {
            compteur(event.getSession().getServletContext()).incrementAndGet();
        }
    }

    @Override
    public void attributeRemoved(HttpSessionBindingEvent event) {
        if ("cne".equals(event.getName())) {
            compteur(event.getSession().getServletContext()).updateAndGet(n -> Math.max(0, n - 1));
        }
    }

    @Override
    public void attributeReplaced(HttpSessionBindingEvent event) {
        // Remplacer la valeur de cne ne change pas le nombre de sessions connectées.
    }
}
