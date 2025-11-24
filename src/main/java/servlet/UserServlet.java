package servlet;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.hibernate.Session;

import dao.daoUtilisateur;
import model.UtilisateurModel;
import util.hibernateUtil;

@WebServlet("/UserServlet")
public class UserServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try (Session session = hibernateUtil.getSessionFactory().openSession()) {
            daoUtilisateur dao = new daoUtilisateur(session);
            List<UtilisateurModel> utilisateurs = dao.getAllUtilisateurs();
            request.setAttribute("utilisateurs", utilisateurs);
            System.out.println("Utilisateurs récupérés avec succès !");
        } catch (Exception e) {
            e.printStackTrace(); // Pour voir l'erreur en console
            request.setAttribute("erreur", "Erreur lors de la récupération des utilisateurs: " + e.getMessage());
        }
        request.setAttribute("content", "employe/employe.jsp");

        request.getRequestDispatcher("jsp/index.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // Récupérer les données envoyées par le formulaire
        String nom = request.getParameter("nom");
        String email = request.getParameter("email");

        // Vérifier si les valeurs sont bien récupérées
        System.out.println("Nom reçu : " + nom);
        System.out.println("Email reçu : " + email);

        // Vérifier que les champs ne sont pas vides
        if (nom == null || nom.isEmpty() || email == null || email.isEmpty()) {
            request.setAttribute("erreur", "Tous les champs sont obligatoires !");
            request.getRequestDispatcher("jsp/index.jsp").forward(request, response);
            return;
        }

        // Insérer en base de données avec Hibernate
        try (Session session = hibernateUtil.getSessionFactory().openSession()) {
            daoUtilisateur dao = new daoUtilisateur(session);
            UtilisateurModel utilisateur = new UtilisateurModel();
            utilisateur.setNom(nom);
            utilisateur.setEmail(email);
            
           
            dao.addUtilisateur(utilisateur);
        
            
            System.out.println("Utilisateur ajouté : " + nom + " - " + email);
        } catch (Exception e) {
            e.printStackTrace();
        }
        

        // Redirection après succès
        response.sendRedirect("UserServlet");
    }
}
