package dao;

import model.UtilisateurModel;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;
import java.util.List;

public class daoUtilisateur {
    
    private Session session;

    public daoUtilisateur(Session session) {
        this.session = session;
    }

    // Récupérer un utilisateur par son ID
    public UtilisateurModel getUtilisateurById(int id) {
        return session.get(UtilisateurModel.class, id);
    }

    // Ajouter un utilisateur à la base de données
    public void addUtilisateur(UtilisateurModel utilisateur) {
        Transaction transaction = null;
        try {
            transaction = session.beginTransaction();
            session.save(utilisateur);
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            e.printStackTrace();
        }
    }

    // Obtenir tous les utilisateurs
    public List<UtilisateurModel> getAllUtilisateurs() {
        String hql = "FROM UtilisateurModel";
        Query<UtilisateurModel> query = session.createQuery(hql, UtilisateurModel.class);
        return query.list();
    }

    // Supprimer un utilisateur par ID
    public boolean deleteUtilisateur(int id) {
        Transaction transaction = null;
        try {
            transaction = session.beginTransaction();
            UtilisateurModel utilisateur = session.get(UtilisateurModel.class, id);
            if (utilisateur != null) { 	 
                session.delete(utilisateur);
                transaction.commit();
                return true;
            } else {
                transaction.rollback();
                return false;
            }
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            e.printStackTrace();
            return false;
        }
    }
}
