import java.util.List;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import model.EmployeModel;
import model.LieuModel;

public class DaoLieu {
	
	Session session;

	public DaoLieu(Session session) {
		// TODO Auto-generated constructor stub
		this.session=session;
	}
	
	public LieuModel getLieuId(Long id) {
		return session.get(LieuModel.class, id);
	}
	
	public List<LieuModel> getAllLieu() {
        String hql = "FROM LieuModel";
        Query<LieuModel> query = session.createQuery(hql, LieuModel.class);
        return query.list();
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
	
	public boolean deleteLieu(Long id) {
		Transaction transaction = null;
        try {
            transaction = session.beginTransaction();
            LieuModel lieu = session.get(LieuModel.class, id);
            if (lieu != null) { 	 
                session.delete(lieu);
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
