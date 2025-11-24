package dao;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.Transaction;


import model.LieuModel;

public class DaoLieu {

	Session session;
	public DaoLieu(Session session) {
		// TODO Auto-generated constructor stub
		this.session=session;
	}
	
	 public LieuModel getLieuCodeLieu(Long codeLieu) {
	        return session.get(LieuModel.class, codeLieu);
	 }
	 
	 public LieuModel getLieuCodeLieu(String codeLieu) {
	        return session.get(LieuModel.class, codeLieu);
	 }
	 
	 public List<LieuModel> getAllLieu(){
		 return session.createQuery("FROM LieuModel", LieuModel.class).list();
	 }

	 public void addLieu(LieuModel lieu) {
	        Transaction transaction = null;
	        try {
	            transaction = session.beginTransaction();
	            session.save(lieu);
	            transaction.commit();
	        } catch (Exception e) {
	            if (transaction != null) transaction.rollback();
	            e.printStackTrace();
	        }
	    }
	 
	     public boolean deleteLieu(Long codeLieu) {
	        Transaction transaction = null;
	        try {
	            transaction = session.beginTransaction();
	            LieuModel lieu = session.get(LieuModel.class, codeLieu);
	            if (lieu != null) {
	                System.out.println("Suppression de lieu avec l'ID : " + codeLieu);
	                session.delete(lieu);
	                transaction.commit();
	                return true;
	            } else {
	                System.out.println("Aucun lieu trouvé avec l'ID : " + codeLieu);
	                transaction.rollback();
	                return false;
	            }
	        } catch (Exception e) {
	            if (transaction != null) transaction.rollback();
	            e.printStackTrace();
	            return false;
	        }
	    }
	     
	     public boolean updateLieu(LieuModel lieu) {
	         Transaction transaction = null;
	         try {
	             LieuModel existingLieu = session.get(LieuModel.class, lieu.getId());
	             
	             if (existingLieu!= null) {
	                 transaction = session.beginTransaction(); // Init transaction seulement si modif
	                 existingLieu.setCodeLieu(lieu.getCodeLieu());
	                 existingLieu.setDesignation(lieu.getDesignation());
	                 existingLieu.setProvince(lieu.getProvince());
	                 // Ajoute d'autres champs à mettre à jour si nécessaire
	                 
	                 transaction.commit(); // Commit les modifications
	                 return true;
	             } else {
	                 System.out.println("Aucun province trouvé avec l'ID : " +lieu.getCodeLieu());
	                 return false;
	             }
	         } catch (Exception e) {
	             if (transaction != null) transaction.rollback();
	             e.printStackTrace();
	             return false;
	         }
	     }

}
