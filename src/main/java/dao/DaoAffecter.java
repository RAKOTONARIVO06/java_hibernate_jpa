package dao;

import model.AffecterModel;
import util.hibernateUtil;

import org.hibernate.Session;
import org.hibernate.Transaction;


import java.util.List;

public class DaoAffecter {

    // Méthode pour récupérer toutes les affectations
	public List<AffecterModel> getAllAffectations() {
	    Session session = hibernateUtil.getSessionFactory().openSession();
	    List<AffecterModel> affectations = null;
	    try {
	        affectations = session.createQuery("FROM AffecterModel", AffecterModel.class).list();
	        System.out.println("Affectations récupérées : ");
	        for (AffecterModel affecter : affectations) {
	            System.out.println(affecter);
	        }
	    } catch (Exception e) {
	        e.printStackTrace();
	    } finally {
	        session.close();
	    }
	    return affectations;
	}


    // Méthode pour récupérer une affectation par son ID
    public AffecterModel getAffectationById(Long id) {
        Session session = hibernateUtil.getSessionFactory().openSession();
        AffecterModel affecter = null;
        try {
            affecter = session.get(AffecterModel.class, id);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            session.close();
        }
        return affecter;
    }

    // Méthode pour ajouter une nouvelle affectation
    public void addAffectation(AffecterModel affecter) {
        Session session = hibernateUtil.getSessionFactory().openSession();
        Transaction transaction = null;
        try {
            transaction = session.beginTransaction();
            session.save(affecter);
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            e.printStackTrace();
        } finally {
            session.close();
        }
    }

    // Méthode pour mettre à jour une affectation existante
    public Boolean updateAffectation(AffecterModel affecter) {
        Session session = hibernateUtil.getSessionFactory().openSession();
        Transaction transaction = null;
        try {
            transaction = session.beginTransaction();
            session.update(affecter);
            transaction.commit();
            return true;
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            e.printStackTrace();
        } finally {
            session.close();
        }
        return true;
        
    }

    // Méthode pour supprimer une affectation
    public void deleteAffectation(Long id) {
        Session session = hibernateUtil.getSessionFactory().openSession();
        Transaction transaction = null;
        try {
            transaction = session.beginTransaction();
            AffecterModel affecter = session.get(AffecterModel.class, id);
            if (affecter != null) {
                session.delete(affecter);
            }
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            e.printStackTrace();
        } finally {
            session.close();
        }
    }
}
