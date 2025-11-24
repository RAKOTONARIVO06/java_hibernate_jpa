package servlet;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.hibernate.Session;

import dao.DaoAffecter;
import dao.DaoEmploye;
import dao.DaoLieu;
import model.AffecterModel;
import model.EmployeModel;
import model.LieuModel;
import util.hibernateUtil;

/**
 * Servlet implementation class AffecterServlet
 */
@WebServlet("/AffecterServlet")
public class AffecterServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
 
   
	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) 
	        throws ServletException, IOException {
	    String action = request.getParameter("action");

	        if ("showaffecter".equals(action)) {
	            DaoAffecter dao = new DaoAffecter();
	            List<AffecterModel> affecterList = dao.getAllAffectations();
                System.out.print("servlet recupere "+affecterList);
	            request.setAttribute("affecterList",affecterList);
	            request.setAttribute("content", "affecter/affecter.jsp");
	            request.getRequestDispatcher("jsp/index.jsp").forward(request, response);

	        } 
	        else if("modifierAffect".equals(action)) {
	        	
	        	Session session = hibernateUtil.getSessionFactory().openSession();
	        	
	        	 DaoEmploye daoEmp = new DaoEmploye(session);
                 List<EmployeModel> employeList = daoEmp.getAllEmploye();
                 request.setAttribute("employeList", employeList);
                 
                 DaoLieu daoLieu = new DaoLieu(session);
                 List<LieuModel> lieuList = daoLieu.getAllLieu();
                 request.setAttribute("lieuList", lieuList);
                 
	        	Long codeLieu=Long.parseLong(request.getParameter("idAffect"));
	        	
	                DaoAffecter dao = new DaoAffecter();
	                AffecterModel affecter = dao.getAffectationById(codeLieu);
	                request.setAttribute("affecter", affecter);
	                request.getRequestDispatcher("jsp/affecter/formulaire.jsp").forward(request, response);
	            
	            request.getRequestDispatcher("jsp/affecter/formulaire.jsp").forward(request, response);

	        }
	        
	        else if ("affecterEmploye".equals(action)) {
	        	   try (Session session = hibernateUtil.getSessionFactory().openSession()) {
	                   DaoEmploye daoEmp = new DaoEmploye(session);
	                   List<EmployeModel> employeList = daoEmp.getAllEmploye();
	                   request.setAttribute("employeList", employeList);
	                   
	                   DaoLieu daoLieu = new DaoLieu(session);
	                   List<LieuModel> lieuList = daoLieu.getAllLieu();
	                   request.setAttribute("lieuList", lieuList);
	                   
	               } catch (Exception e) {
	                   e.printStackTrace();
	                   request.setAttribute("erreur", "Erreur lors de la récupération des employés: " + e.getMessage());
	               }
	            request.getRequestDispatcher("jsp/affecter/formulaire.jsp").forward(request, response);

	        } else {
	            // Si l'action est inconnue, rediriger vers une page par défaut avec un message
	            request.setAttribute("erreur", "Action inconnue !");
	            request.getRequestDispatcher("jsp/index.jsp").forward(request, response);
	        }

	        
	       
	  
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	// Méthode qui est appelée lors d'une requête POST
	protected void doPost(HttpServletRequest request, HttpServletResponse response) 
	        throws ServletException, IOException {
	    String action = request.getParameter("action");
	   // Long idAffectation = Long.parseLong(request.getParameter("idAffectation"));

	    if ("valider".equals(action)) {
	        try {
	        	 Session session = hibernateUtil.getSessionFactory().openSession();
	        	
	        	
	        		  // Récupérer les valeurs envoyées par le formulaire
		            Long idEmploye = Long.parseLong(request.getParameter("idEmp"));
		            Long idLieu = Long.parseLong(request.getParameter("idLieu"));
		            String codeLieu = request.getParameter("codeLieu");
		            String codeEmp = request.getParameter("codeEmp");
		            String dateAffectation = request.getParameter("date");

		            // Créer des objets EmployeModel et LieuModel en fonction des IDs reçus
		           
		            DaoEmploye daoEmp = new DaoEmploye(session);
		            EmployeModel employe = daoEmp.getEmployeId(idEmploye);
		            DaoLieu daoLieu = new DaoLieu(session);
		            LieuModel lieu = daoLieu.getLieuCodeLieu(idLieu);
		           

		            // Créer une nouvelle instance de AffecterModel avec ces valeurs
		            AffecterModel affecter = new AffecterModel();
		            affecter.setEmploye(employe);
		            affecter.setLieu(lieu);
		            affecter.setCodeEmpl(employe.getCodeEmp());
		            affecter.setCodeLieu(lieu.getCodeLieu());
		            affecter.setDateAffectation(dateAffectation);

		            // Ajouter cette affectation à la base de données
		            DaoAffecter daoAffecter = new DaoAffecter();
		            daoAffecter.addAffectation(affecter);
		            
		            System.out.println("ity ilay code:"+codeEmp+" "+codeLieu);

		            // Rediriger vers la page des affectations avec un message de succès
		           response.sendRedirect("AffecterServlet?action=showaffecter");
	        		
	        	
	          
	        } catch (Exception e) {
	            // En cas d'erreur, afficher un message d'erreur
	            e.printStackTrace();
	            request.setAttribute("content", "Une erreur est survenue : " + e.getMessage());
	            request.getRequestDispatcher("jsp/index.jsp").forward(request, response);
	        }
	    }
	    
	    if ("delete".equals(action)) {
	    	 Long id = Long.parseLong(request.getParameter("id"));
	            System.out.println("Suppression demandée pour l'affectation avec l'ID: " + id);
	            try (Session session = hibernateUtil.getSessionFactory().openSession()) {
	                DaoAffecter dao = new DaoAffecter();
	                dao.deleteAffectation(id);
	            }
	            response.sendRedirect("AffecterServlet?action=showaffecter");
	            return;
	    }
	}


}
