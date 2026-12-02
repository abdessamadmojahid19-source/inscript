package ma.ensaf.inscript.dao;

import java.util.List;
import ma.ensaf.inscript.model.Module;

public interface ModuleDao {
    List<ma.ensaf.inscript.model.Module> findAll();                    // ORDER BY filiere, semestre, code
    List<ma.ensaf.inscript.model.Module> findByFiliere(String filiere); // ORDER BY semestre, code
    Module findByCode(String code);            // null if absent
    void save(Module module);
    void delete(String code);
    boolean prendrePlace(String code);
}