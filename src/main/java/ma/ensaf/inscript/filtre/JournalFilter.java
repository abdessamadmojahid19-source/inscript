package ma.ensaf.inscript.filtre;

import java.io.IOException;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.FilterConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpServletResponseWrapper;

/** Trace la requête avant la servlet et le statut final après la servlet. */
public class JournalFilter implements Filter {

    @Override
    public void init(FilterConfig filterConfig) {
        // Aucun paramètre nécessaire.
    }

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {
        HttpServletRequest req = (HttpServletRequest) request;
        StatusResponseWrapper res = new StatusResponseWrapper((HttpServletResponse) response);
        long debut = System.nanoTime();
        String uri = req.getRequestURI();
        System.out.println("--> " + req.getMethod() + " " + uri + " avant");
        try {
            chain.doFilter(req, res);
        } finally {
            long dureeMs = (System.nanoTime() - debut) / 1_000_000L;
            System.out.println("<-- " + res.getStatus() + " " + uri + " en " + dureeMs + " ms après");
        }
    }

    @Override
    public void destroy() {
        // Rien à libérer.
    }

    private static final class StatusResponseWrapper extends HttpServletResponseWrapper {
        private int status = HttpServletResponse.SC_OK;

        StatusResponseWrapper(HttpServletResponse response) {
            super(response);
        }

        @Override
        public void setStatus(int sc) {
            status = sc;
            super.setStatus(sc);
        }

        @Override
        public void sendError(int sc) throws IOException {
            status = sc;
            super.sendError(sc);
        }

        @Override
        public void sendError(int sc, String msg) throws IOException {
            status = sc;
            super.sendError(sc, msg);
        }

        @Override
        public void sendRedirect(String location) throws IOException {
            status = HttpServletResponse.SC_FOUND;
            super.sendRedirect(location);
        }

        @Override
        public int getStatus() {
            return status;
        }
    }
}
