package servlet;

import java.io.IOException;
import java.util.Arrays;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.hibernate.Session;

import com.google.gson.Gson;

import dao.DaoEmploye;
import model.EmployeModel;
import util.hibernateUtil;

@WebServlet("/EmployeServlet")
public class EmployeServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String action = request.getParameter("action");

        try (Session session = hibernateUtil.getSessionFactory().openSession()) {
            DaoEmploye dao = new DaoEmploye(session);
            List<EmployeModel> employeList;

            if ("addEmploye".equals(action)) {
                // Rediriger vers le formulaire d'ajout
                request.getRequestDispatcher("jsp/employe/formulaire.jsp").forward(request, response);
                return;
            }

            if ("modifierEmp".equals(action)) {
                Long id = Long.parseLong(request.getParameter("idMod"));
                EmployeModel employe = dao.getEmployeId(id);
                request.setAttribute("employes", employe);
                request.getRequestDispatcher("jsp/employe/formulaire.jsp").forward(request, response);
                return;
            }

            if ("search".equals(action)) {
                String value = request.getParameter("search");

                // Vérification que la valeur de recherche n'est pas vide ou nulle
                if (value != null && !value.trim().isEmpty()) {
                    try {
                        // Appel au DAO pour récupérer la liste d'employés correspondant à la recherche
                        employeList = dao.getEmployeCodeNom(value);
                        System.out.println("Liste des employés: " + employeList);

                        // Vérification que la liste d'employés n'est pas vide
                        if (employeList != null && !employeList.isEmpty()) {
                            response.setContentType("application/json");
                            response.setCharacterEncoding("UTF-8");

                            Gson gson = new Gson();
                            String json = gson.toJson(employeList);
                            System.out.println("JSON des employés: " + json);

                            // Envoi de la réponse JSON
                            response.getWriter().write(json);
                        } else {
                            // Si aucune correspondance n'est trouvée, renvoi d'un tableau vide
                            response.getWriter().write("[]");
                        }
                    } catch (Exception e) {
                        // Gestion d'une exception de manière plus détaillée
                        e.printStackTrace();
                        response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
                        response.getWriter().write("{\"error\":\"Une erreur est survenue lors de la recherche\"}");
                    }
                } else {
                    // Si le paramètre 'search' est manquant ou vide, renvoi d'un message d'erreur
                    response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
                    response.getWriter().write("{\"error\":\"Paramètre 'search' manquant ou invalide\"}");
                }

                return; // Empêche l'exécution du forward JSP

            } else {
                // Si l'action n'est pas 'search', récupère tous les employés
                employeList = dao.getAllEmploye();
                // Log ou logique pour traiter cette action (pas spécifiée dans ton code)
            }


            request.setAttribute("employes", employeList);
            request.setAttribute("content", "employe/employe.jsp");

        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("erreur", "Erreur lors de la récupération des employés: " + e.getMessage());
        }

        request.getRequestDispatcher("jsp/index.jsp").forward(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String action = request.getParameter("action");

        if ("delete".equals(action)) {
            Long id = Long.parseLong(request.getParameter("id"));
            System.out.println("Suppression demandée pour l'employé avec l'ID: " + id);
            try (Session session = hibernateUtil.getSessionFactory().openSession()) {
                DaoEmploye dao = new DaoEmploye(session);
                dao.deleteEmploye(id);
            }
            response.sendRedirect("EmployeServlet");
            return;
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
            
            
            String codeEmp = request.getParameter("codeEmp");
            String nom = request.getParameter("nom");
            String poste = request.getParameter("poste");

          

            try (Session session = hibernateUtil.getSessionFactory().openSession()) {
                DaoEmploye dao = new DaoEmploye(session);
                EmployeModel employe = dao.getEmployeId(id);

                if (employe != null) {
                	employe.setCodeEmp(codeEmp);
                    employe.setNom(nom);
                    employe.setPoste(poste);

                    boolean updated = dao.updateEmploye(employe);
                    if (updated) {
                        System.out.println("Modification réussie !");
                        response.sendRedirect("EmployeServlet");
                    } else {
                        System.out.println("Échec de la modification !");
                        request.setAttribute("erreur", "Modification non enregistrée !");
                        request.getRequestDispatcher("jsp/employe/formulaire.jsp").forward(request, response);
                    }
                } else {
                    System.out.println("Employé introuvable !");
                    request.setAttribute("erreur", "Employé introuvable !");
                    request.getRequestDispatcher("jsp/employe/formulaire.jsp").forward(request, response);
                }
            } catch (Exception e) {
                e.printStackTrace();
                request.setAttribute("erreur", "Une erreur est survenue lors de la modification !");
                request.getRequestDispatcher("jsp/employe/formulaire.jsp").forward(request, response);
            }
        }

        
        if("valider".equals(action)) {
        	// Ajouter un employé
        	String codeEmp = request.getParameter("codeEmp");
            String nom = request.getParameter("nom");
            String poste = request.getParameter("poste");

       

            try (Session session = hibernateUtil.getSessionFactory().openSession()) {
                DaoEmploye dao = new DaoEmploye(session);
                EmployeModel employe = new EmployeModel();
                employe.setCodeEmp(codeEmp);
                employe.setNom(nom);
                employe.setPoste(poste);
                dao.addEmploye(employe);
            }

            response.sendRedirect("EmployeServlet");
        }
    }

}
