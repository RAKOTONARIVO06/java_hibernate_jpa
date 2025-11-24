package model;

import javax.persistence.*;

@Entity
@Table(name = "affecter")
public class AffecterModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(cascade = {CascadeType.MERGE, CascadeType.REFRESH})
    @JoinColumn(name = "employe_id", referencedColumnName = "id", nullable = false)
    private EmployeModel employe;

    @ManyToOne(cascade = {CascadeType.MERGE, CascadeType.REFRESH})
    @JoinColumn(name = "lieu_id", referencedColumnName = "id", nullable = false)
    private LieuModel lieu;
    
    
    @Column(name = "codeLieu")
    private String codeLieu;
    
    @Column(name = "codeEmpl")
    private String codeEmpl;
    
    @Column(name = "dateAffectation")
    private String dateAffectation;

    public AffecterModel() {}

    public AffecterModel(EmployeModel employe, LieuModel lieu, String codeEmpl,String codeLieu,String dateAffectation) {
        this.employe = employe;
        this.lieu = lieu;
        this.codeEmpl = codeEmpl;
        this.codeLieu = codeLieu;
        this.dateAffectation = dateAffectation;
    }

    public Long getId() { 
        return id;
    }

    public void setId(Long id) { 
        this.id = id;
    }

    public EmployeModel getEmploye() { 
        return employe;
    }

    public void setEmploye(EmployeModel employe) { 
        this.employe = employe;
    }

    public LieuModel getLieu() { 
        return lieu;
    }

    public void setLieu(LieuModel lieu) { 
        this.lieu = lieu;
    }
    

    public String getCodeLieu() {
		return codeLieu;
	}

	public void setCodeLieu(String codeLieu) {
		this.codeLieu = codeLieu;
	}

	public String getCodeEmpl() {
		return codeEmpl;
	}

	public void setCodeEmpl(String codeEmpl) {
		this.codeEmpl = codeEmpl;
	}

	public String getDateAffectation() { 
        return dateAffectation;
    }

    public void setDateAffectation(String dateAffectation) { 
        this.dateAffectation = dateAffectation;
    }
}
