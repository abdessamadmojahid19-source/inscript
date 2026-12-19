package ma.ensaf.inscript.filtre;

import java.io.IOException;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class MaintenanceFilter implements Filter {

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {
        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse res = (HttpServletResponse) response;
        ServletContext context = req.getServletContext();
        boolean maintenance = Boolean.TRUE.equals(context.getAttribute("maintenance"));
        String uri = req.getRequestURI();
        String contextPath = req.getContextPath();
        String chemin = uri.substring(Math.min(contextPath.length(), uri.length()));
        boolean administration = chemin.startsWith("/admin/") || "/admin".equals(chemin);
        boolean connexion = "/connexion".equals(chemin);

        if (maintenance && !administration && !connexion) {
            res.sendError(HttpServletResponse.SC_SERVICE_UNAVAILABLE, "Inscript'ENSA est en maintenance");
            return;
        }
        chain.doFilter(request, response);
    }
}
