package dao;

import java.util.List;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import model.EmployeModel;

public class DaoEmploye {

    private Session session;

    public DaoEmploye(Session session) {
        this.session = session;
    }

    // Récupérer un employé par son ID
    public EmployeModel getEmployeId(Long id) {
        return session.get(EmployeModel.class, id);
    }

   
    public List<EmployeModel> getEmployeCodeNom(String keyword) {
        String hql = "FROM EmployeModel e WHERE e.codeEmp LIKE :keyword OR e.nom LIKE :keyword";
        Query<EmployeModel> query = session.createQuery(hql, EmployeModel.class);
        query.setParameter("keyword", "%" + keyword + "%"); // Ajout des wildcards pour LIKE
        return query.list(); // ✅ Retourne une liste d'objets EmployeModel
    }
    
    // Récupérer tous les employés
    public List<EmployeModel> getAllEmploye() {
   
        return session.createQuery("FROM EmployeModel", EmployeModel.class).list();
    }

    // Ajouter un employé
    public void addEmploye(EmployeModel employe) {
        Transaction transaction = null;
        try {
            transaction = session.beginTransaction();
            session.save(employe);
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            e.printStackTrace();
        }
    }

    // Supprimer un employé
    public boolean deleteEmploye(Long id) {
        Transaction transaction = null;
        try {
            transaction = session.beginTransaction();
            EmployeModel employe = session.get(EmployeModel.class, id);
            if (employe != null) {
                System.out.println("Suppression de l'employé  : " + id);
                session.delete(employe);
                transaction.commit();
                return true;
            } else {
                System.out.println("Aucun employe  : " + id);
                transaction.rollback();
                return false;
            }
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            e.printStackTrace();
            return false;
        }
    }
    
 // Mettre à jour un employé
    public boolean updateEmploye(EmployeModel employe) {
        Transaction transaction = null;
        try {
            EmployeModel existingEmploye = session.get(EmployeModel.class, employe.getId());
            
            if (existingEmploye != null) {
                transaction = session.beginTransaction(); // Init transaction seulement si modif
                existingEmploye.setNom(employe.getNom());
                existingEmploye.setPoste(employe.getPoste());
                // Ajoute d'autres champs à mettre à jour si nécessaire
                
                transaction.commit(); // Commit les modifications
                return true;
            } else {
                System.out.println("Aucun employé trouvé avec l'ID : " + employe.getCodeEmp());
                return false;
            }
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            e.printStackTrace();
            return false;
        }
    }

}
