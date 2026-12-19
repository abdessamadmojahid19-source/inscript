package ma.ensaf.inscript.model;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

/** L'inscription d'un étudiant à un module : une ligne de la table inscription. */
@Entity
@Table(name = "inscription")
public class Inscription {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "etudiant_id")       // la clé étrangère vers etudiant
    private Etudiant etudiant;

    @ManyToOne
    @JoinColumn(name = "module_code")       // la clé étrangère vers module
    private Module module;

    @Column(name = "date_inscription")
    private LocalDate dateInscription;

    public Inscription() {
    }

    public Inscription(Etudiant etudiant, Module module, LocalDate dateInscription) {
        this.etudiant = etudiant;
        this.module = module;
        this.dateInscription = dateInscription;
    }

    public Long getId() {
        return id;
    }

    public Etudiant getEtudiant() {
        return etudiant;
    }

    public Module getModule() {
        return module;
    }

    public LocalDate getDateInscription() {
        return dateInscription;
    }
}