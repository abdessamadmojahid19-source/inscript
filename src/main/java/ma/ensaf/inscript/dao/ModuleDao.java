package ma.ensaf.inscript.dao;

import java.util.List;

import ma.ensaf.inscript.model.Module;

public interface ModuleDao {
    List<Module> findAll();
    List<Module> findByFiliere(String filiere);
    Module findByCode(String code);
    void save(Module module);
    void delete(String code);
}