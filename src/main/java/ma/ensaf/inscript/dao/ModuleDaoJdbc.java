package ma.ensaf.inscript.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import ma.ensaf.inscript.model.Module;

public class ModuleDaoJdbc implements ModuleDao {
    private static final String COLS = "code, intitule, filiere, semestre, places";
    private final String url, utilisateur, motDePasse;

    public ModuleDaoJdbc(String url, String utilisateur, String motDePasse) {
        this.url = url; this.utilisateur = utilisateur; this.motDePasse = motDePasse;
    }

    private Connection ouvrir() throws SQLException {
        return DriverManager.getConnection(url, utilisateur, motDePasse);
    }

    private Module lire(ResultSet rs) throws SQLException {
        Module m = new Module();   // adapt to the provided Module (setters or constructor).
        m.setCode(rs.getString("code"));
        m.setIntitule(rs.getString("intitule"));
        m.setFiliere(rs.getString("filiere"));
        m.setSemestre(rs.getInt("semestre"));
        m.setPlaces(rs.getInt("places"));
        return m;
    }

    private List<Module> lister(String sql, String param) {
        try (Connection cx = ouvrir(); PreparedStatement ps = cx.prepareStatement(sql)) {
            if (param != null) ps.setString(1, param);
            try (ResultSet rs = ps.executeQuery()) {
                List<Module> r = new ArrayList<>();
                while (rs.next()) r.add(lire(rs));
                return r;
            }
        } catch (SQLException e) {
            throw new DaoException("Lecture des modules impossible", e);
        }
    }

    @Override public List<Module> findAll() {
        return lister("SELECT " + COLS + " FROM module ORDER BY filiere, semestre, code", null);
    }

    @Override public List<Module> findByFiliere(String filiere) {
        return lister("SELECT " + COLS + " FROM module WHERE filiere = ? ORDER BY semestre, code", filiere);
    }

    @Override public Module findByCode(String code) {
        List<Module> r = lister("SELECT " + COLS + " FROM module WHERE code = ?", code);
        return r.isEmpty() ? null : r.get(0);
    }

    @Override public void save(Module m) {
        String sql = "INSERT INTO module (code, intitule, filiere, semestre, places) VALUES (?,?,?,?,?)";
        try (Connection cx = ouvrir(); PreparedStatement ps = cx.prepareStatement(sql)) {
            ps.setString(1, m.getCode());
            ps.setString(2, m.getIntitule());
            ps.setString(3, m.getFiliere());
            ps.setInt(4, m.getSemestre());
            ps.setInt(5, m.getPlaces());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new DaoException("Enregistrement impossible : " + m.getCode(), e);
        }
    }

    @Override public void delete(String code) {
        try (Connection cx = ouvrir();
             PreparedStatement ps = cx.prepareStatement("DELETE FROM module WHERE code = ?")) {
            ps.setString(1, code);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new DaoException("Suppression impossible : " + code, e);
        }
    }

    @Override public boolean prendrePlace(String code) {
        try (Connection cx = ouvrir();
             PreparedStatement ps = cx.prepareStatement(
                     "UPDATE module SET places = places - 1 WHERE code = ? AND places > 0")) {
            ps.setString(1, code);
            return ps.executeUpdate() == 1;
        } catch (SQLException e) {
            throw new DaoException("Prise de place impossible : " + code, e);
        }
    }
}