package servlet;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.hibernate.Session;

import dao.DaoEmploye;
import dao.DaoLieu;
import model.EmployeModel;
import model.LieuModel;
import util.hibernateUtil;

/**
 * Servlet implementation class LieuServlet
 */
@WebServlet("/LieuServlet")
public class LieuServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public LieuServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
        String action = request.getParameter("action");
        if("modifierLieu".equals(action)) {
        	Long codeLieu=Long.parseLong(request.getParameter("id"));
        	 try (Session session = hibernateUtil.getSessionFactory().openSession()) {
                DaoLieu dao = new DaoLieu(session);
                LieuModel lieu = dao.getLieuCodeLieu(codeLieu);
                request.setAttribute("lieu", lieu);
                request.getRequestDispatcher("jsp/lieu/formulaire.jsp").forward(request, response);
             } catch (Exception e) {
                 e.printStackTrace();
                 request.setAttribute("erreur", "Erreur lors de la récupération des employés: " + e.getMessage());
             }
        }
        
        if ("addLieu".equals(action)) {
            // Rediriger vers le formulaire d'ajout
            request.getRequestDispatcher("jsp/lieu/formulaire.jsp").forward(request, response);
            return;
        }
        
        try (Session session = hibernateUtil.getSessionFactory().openSession()) {
            DaoLieu dao = new DaoLieu(session);
            List<LieuModel> lieuList = dao.getAllLieu();
            request.setAttribute("lieuList", lieuList);
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("erreur", "Erreur lors de la récupération des employés: " + e.getMessage());
        }
        
		  request.setAttribute("content", "lieu/lieu.jsp");
	      request.getRequestDispatcher("jsp/index.jsp").forward(request, response);
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		String action=request.getParameter("action");
		if("valider".equals(action)) {
        	// Ajouter un employé
			String code = request.getParameter("codeLieu");
            String design = request.getParameter("design");
            String province = request.getParameter("province");

            try (Session session = hibernateUtil.getSessionFactory().openSession()) {
                DaoLieu dao = new DaoLieu(session);
                LieuModel lieu = new LieuModel();
                lieu.setCodeLieu(code);
                lieu.setDesignation(design);
                lieu.setProvince(province);
                dao.addLieu(lieu);
            }

            response.sendRedirect("LieuServlet");
        }
		if ("modifier".equals(action)) {
            Long id = null;
            try {
                id = Long.parseLong(request.getParameter("id"));
                System.out.println("ID reçu pour modification : " + id);
            } catch (NumberFormatException e) {
                System.out.println("Erreur de conversion de l'ID !");
                request.setAttribute("erreur", "ID invalide !");
                request.getRequestDispatcher("jsp/employe/formulaire.jsp").forward(request, response);
                return;
            }

            String codeLieu = request.getParameter("codeLieu");
            String designation= request.getParameter("design");
            String province=request.getParameter("province");

            try (Session session = hibernateUtil.getSessionFactory().openSession()) {
                DaoLieu dao = new DaoLieu(session);
                LieuModel lieu = dao.getLieuCodeLieu(id);

                if (lieu != null) {
                    lieu.setCodeLieu(codeLieu);
                    lieu.setDesignation(designation);
                    lieu.setProvince(province);

                    boolean updated = dao.updateLieu(lieu);
                    if (updated) {
                        System.out.println("Modification réussie !");
                        response.sendRedirect("LieuServlet");
                    } else {
                        System.out.println("Échec de la modification !");
                        request.setAttribute("erreur", "Modification non enregistrée !");
                        request.getRequestDispatcher("jsp/employe/formulaire.jsp").forward(request, response);
                    }
                } else {
                    System.out.println("Employé introuvable !");
                    request.setAttribute("erreur", "lieu introuvable !");
                    request.getRequestDispatcher("jsp/lieu/formulaire.jsp").forward(request, response);
                }
            } catch (Exception e) {
                e.printStackTrace();
                request.setAttribute("erreur", "Une erreur est survenue lors de la modification !");
                request.getRequestDispatcher("jsp/lieu/formulaire.jsp").forward(request, response);
            }
        }

		
		if ("delete".equals(action)) {
	        Long codeLieu = Long.parseLong(request.getParameter("codeLieu"));
	        System.out.println("Suppression demandée pour le codeLieu: " + codeLieu);
	        try (Session session = hibernateUtil.getSessionFactory().openSession()) {
	            DaoLieu dao = new DaoLieu(session);
	            dao.deleteLieu(codeLieu);
	        }
	        response.sendRedirect("LieuServlet");
	        return;
	    }
	}
	
	

}
