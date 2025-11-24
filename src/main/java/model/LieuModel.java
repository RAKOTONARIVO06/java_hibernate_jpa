package model;

import java.io.Serializable;
import java.util.List;
import javax.persistence.*;

@Entity
@Table(name = "lieu")
public class LieuModel implements Serializable{
    
	private static final long serialVersionUID = 1L;
	
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "codeLieu", unique = true, nullable = false)
    private String codeLieu;

    @Column(name = "designation")
    private String designation;

    @Column(name = "province")
    private String province;

    @OneToMany(mappedBy = "lieu", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private List<AffecterModel> affectations;


    // Constructeur sans argument
    public LieuModel() {}

    // Constructeur avec paramètres
    public LieuModel(String codeLieu, String designation, String province) {
        this.codeLieu = codeLieu;
        this.designation = designation;
        this.province = province;
    }

    // Getters et Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCodeLieu() {
        return codeLieu;
    }

    public void setCodeLieu(String codeLieu) {
        this.codeLieu = codeLieu;
    }

    public String getDesignation() {
        return designation;
    }

    public void setDesignation(String designation) {
        this.designation = designation;
    }

    public String getProvince() {
        return province;
    }

    public void setProvince(String province) {
        this.province = province;
    }

    public List<AffecterModel> getAffectations() {
        return affectations;
    }

    public void setAffectations(List<AffecterModel> affectations) {
        this.affectations = affectations;
    }
}
