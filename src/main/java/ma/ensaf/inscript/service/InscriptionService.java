package ma.ensaf.inscript.service;

import java.time.LocalDate;
import java.util.List;

import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

import ma.ensaf.inscript.model.Etudiant;
import ma.ensaf.inscript.model.Inscription;
import ma.ensaf.inscript.model.Module;

/** Les règles métier. Chaque méthode publique est une transaction. */
@Stateless
public class InscriptionService {

    @PersistenceContext
    private EntityManager em;

    // ------------------------------------------------------------------ lectures

    /** @return l'étudiant, ou null si le CNE ou le mot de passe est faux */
    public Etudiant authentifier(String cne, String motDePasse) {
        Etudiant etudiant = etudiant(cne);
        if (etudiant != null && etudiant.getMotDePasse().equals(motDePasse)) {
            return etudiant;
        }
        return null;
    }

    /** @return l'étudiant, ou null s'il n'existe pas */
    public Etudiant etudiant(String cne) {
        return em.createQuery("SELECT e FROM Etudiant e WHERE e.cne = :cne", Etudiant.class)
                .setParameter("cne", cne)
                .getSingleResultOrNull();
    }

    public List<Inscription> inscriptionsDe(String cne) {
        return em.createQuery(
                        "SELECT i FROM Inscription i WHERE i.etudiant.cne = :cne ORDER BY i.module.code",
                        Inscription.class)
                .setParameter("cne", cne)
                .getResultList();
    }

    public List<Etudiant> inscritsA(String code) {
        return em.createQuery(
                        "SELECT i.etudiant FROM Inscription i WHERE i.module.code = :code"
                                + " ORDER BY i.etudiant.nom", Etudiant.class)
                .setParameter("code", code)
                .getResultList();
    }

    // ------------------------------------------------------------------ inscriptions

    /** Inscrit un étudiant à un module (R1, R2, R3). */
    public void inscrire(String cne, String code) {
        Etudiant etudiant = etudiant(cne);
        Module module = em.find(Module.class, code);
        if (etudiant == null || module == null) {
            throw new InscriptionException("Étudiant ou module inconnu");
        }
        if (estInscrit(etudiant, module)) {                                     // R2
            throw new InscriptionException("Déjà inscrit(e) à " + code);
        }
        ajouter(etudiant, module);
    }

    /**
     * Inscrit un étudiant à tous les modules d'un semestre : tout ou rien (R4).
     * @return le nombre de nouvelles inscriptions
     */
    public int inscrireAuSemestre(String cne, int semestre) {
        Etudiant etudiant = etudiant(cne);
        if (etudiant == null) {
            throw new InscriptionException("Étudiant inconnu");
        }
        List<Module> modules = em.createQuery(
                        "SELECT m FROM Module m WHERE m.filiere = :filiere AND m.semestre = :semestre"
                                + " ORDER BY m.code", Module.class)
                .setParameter("filiere", etudiant.getFiliere())
                .setParameter("semestre", semestre)
                .getResultList();
        int nombre = 0;
        for (Module module : modules) {
            if (!estInscrit(etudiant, module)) {
                ajouter(etudiant, module);      // au premier refus, tout est annulé (R4)
                em.flush();                     // envoie le SQL maintenant, sans valider
                nombre++;
            }
        }
        return nombre;
    }

    private boolean estInscrit(Etudiant etudiant, Module module) {
        Long nombre = em.createQuery(
                        "SELECT COUNT(i) FROM Inscription i"
                                + " WHERE i.etudiant = :etudiant AND i.module = :module", Long.class)
                .setParameter("etudiant", etudiant)
                .setParameter("module", module)
                .getSingleResult();
        return nombre > 0;
    }

    private void ajouter(Etudiant etudiant, Module module) {
        if (!module.getFiliere().equals(etudiant.getFiliere())) {               // R1
            throw new InscriptionException(module.getCode()
                    + " n'est pas un module de la filière " + etudiant.getFiliere());
        }
        if (module.isComplet()) {                                               // R3
            throw new InscriptionException(module.getCode() + " est complet");
        }
        em.persist(new Inscription(etudiant, module, LocalDate.now()));
        try { Thread.sleep(200); }                       // TEMPORAIRE
        catch (InterruptedException e) { Thread.currentThread().interrupt(); }
        module.setPlaces(module.getPlaces() - 1);   // entité gérée : UPDATE à la validation
    }
}