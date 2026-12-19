package ma.ensaf.inscript.model;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.persistence.Version;

/** Un module d'enseignement : une ligne de la table module. */
@Entity
@Table(name = "module")
public class Module {

    @Id
    private String code;        // une lettre majuscule et trois chiffres : M231

    private String intitule;
    private String filiere;     // GI ou GM
    private int semestre;       // de 1 à 10
    private int places;         // places restantes

     @Version
    private int version;        // géré par JPA, jamais modifié par notre code

    @OneToMany(mappedBy = "module")     // "module" = l'attribut de la classe Inscription
    private List<Inscription> inscriptions = new ArrayList<>();

    public Module() {           // constructeur sans paramètre : obligatoire pour JPA
    }

    public Module(String code, String intitule, String filiere, int semestre, int places) {
        this.code = code;
        this.intitule = intitule;
        this.filiere = filiere;
        this.semestre = semestre;
        this.places = places;
    }

    public boolean isComplet() {
        return places <= 0;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getIntitule() {
        return intitule;
    }

    public void setIntitule(String intitule) {
        this.intitule = intitule;
    }

    public String getFiliere() {
        return filiere;
    }

    public void setFiliere(String filiere) {
        this.filiere = filiere;
    }

    public int getSemestre() {
        return semestre;
    }

    public void setSemestre(int semestre) {
        this.semestre = semestre;
    }

    public int getPlaces() {
        return places;
    }

    public void setPlaces(int places) {
        this.places = places;
    }

    public int getVersion() {
        return version;
    }

    public List<Inscription> getInscriptions() {
        return inscriptions;
    }
}