package ma.ensaf.inscript.web;

import java.io.IOException;
import java.io.Writer;

import jakarta.inject.Inject;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import ma.ensaf.inscript.dao.ModuleDao;
import ma.ensaf.inscript.model.Module;

@WebServlet("*.csv")
public class CsvServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Inject
    private ModuleDao moduleDao;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        response.setContentType("text/csv;charset=UTF-8");
        response.setHeader("Content-Disposition", "attachment; filename=\"catalogue.csv\"");
        StringBuilder contenu = new StringBuilder("code,intitule,filiere,semestre,places\r\n");
        for (Module module : moduleDao.findAll()) {
            contenu.append(csv(module.getCode())).append(',')
                    .append(csv(module.getIntitule())).append(',')
                    .append(csv(module.getFiliere())).append(',')
                    .append(module.getSemestre()).append(',')
                    .append(module.getPlaces()).append("\r\n");
        }
        Writer out = response.getWriter();
        out.write(contenu.toString());
    }

    private String csv(String valeur) {
        if (valeur == null) return "\"\"";
        return "\"" + valeur.replace("\"", "\"\"") + "\"";
    }
}