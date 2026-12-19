package ma.ensaf.inscript.dao;

import java.util.List;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;

import ma.ensaf.inscript.model.Module;

@ApplicationScoped      // un seul objet pour toute l'application
@Transactional          // chaque méthode s'exécute dans une transaction
public class ModuleDaoJpa implements ModuleDao {

    @PersistenceContext         // l'EntityManager est fourni par le serveur
    private EntityManager em;

    @Override
    public List<Module> findAll() {
        return em.createQuery(
                        "SELECT m FROM Module m ORDER BY m.filiere, m.semestre, m.code", Module.class)
                .getResultList();
    }

    @Override
    public List<Module> findByFiliere(String filiere) {
        return em.createQuery(
                        "SELECT m FROM Module m WHERE m.filiere = :filiere ORDER BY m.semestre, m.code",
                        Module.class)
                .setParameter("filiere", filiere)       // jamais de concaténation
                .getResultList();
    }

    @Override
    public Module findByCode(String code) {
        return em.find(Module.class, code);             // null si le module n'existe pas
    }

    @Override
    public void save(Module module) {
        em.persist(module);                             // INSERT
    }

    @Override
    public void delete(String code) {
        Module module = em.find(Module.class, code);
        if (module != null) {
            em.remove(module);                          // DELETE
        }
    }
}