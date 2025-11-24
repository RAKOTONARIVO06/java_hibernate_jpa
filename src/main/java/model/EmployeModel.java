package model;

import java.io.Serializable;
import java.util.List;
import javax.persistence.*;

@Entity
@Table(name = "employe")
public class EmployeModel implements Serializable {
	private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "codeEmp", unique = true, nullable = false)
    private String codeEmp;

    @Column(name = "nom")
    private String nom;

    @Column(name = "poste")
    private String poste;

    @OneToMany(mappedBy = "employe", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    
    private List<AffecterModel> affectations;

    // Constructeur sans argument
    public EmployeModel() {}

    // Constructeur avec paramètres
    public EmployeModel(String codeEmp, String nom, String poste) {
        this.codeEmp = codeEmp;
        this.nom = nom;
        this.poste = poste;
    }

    // Getters et Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCodeEmp() {
        return codeEmp;
    }

    public void setCodeEmp(String codeEmp) {
        this.codeEmp = codeEmp;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getPoste() {
        return poste;
    }

    public void setPoste(String poste) {
        this.poste = poste;
    }

    public List<AffecterModel> getAffectations() {
        return affectations;
    }

    public void setAffectations(List<AffecterModel> affectations) {
        this.affectations = affectations;
    }
}
