<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Gestion des Employés</title>
    <!-- Lien vers le CSS de Bootstrap pour une meilleure mise en forme -->
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/bootstrap/5.3.0-alpha1/css/bootstrap.min.css">
    <script src="https://code.jquery.com/jquery-3.6.0.min.js"></script>
    <script type="text/javascript"><%@ include file="./javascript.js" %></script>
    
    <style>
        table {
            width: 100%;
            border-collapse: collapse;
        }
        th, td {
            padding: 8px;
            text-align: center;
        }
        th {
            background-color: #f8f9fa;
        }
        button {
            padding: 5px 10px;
            cursor: pointer;
        }
    </style>
</head>
<body>
    <div class="container mt-5">
        <h1 class="mb-4">Gestion des Employés</h1>
        <input type="search" id="search-person" class="form-control"  placeholder="search">
        <!-- Lien pour ajouter un employé avec bouton stylisé -->
        <a href="EmployeServlet?action=addEmploye" class="btn btn-success mb-3" style="margin-top:30px;">Ajouter un employé</a>
        
        <table id="dataTable" class="table table-bordered">
            <thead>
                <tr>
                    <th>Code Employé</th>
                    <th>Nom</th>
                    <th>Poste</th>
                    <th>Actions</th>
                </tr>
            </thead>
            <tbody>
                <c:forEach var="employe" items="${employes}">
                    <tr>
                        <td><c:out value="${employe.codeEmp}"/></td>
                        <td><c:out value="${employe.nom}"/></td>
                        <td><c:out value="${employe.poste}"/></td>
                        <td>
                            <!-- Bouton de modification avec style Bootstrap -->
                            <a href="EmployeServlet?action=modifierEmp&idMod=${employe.id}" class="btn btn-outline-primary btn-sm">Modifier</a>

                            <!-- Formulaire de suppression -->
                            <form action="EmployeServlet" method="POST" style="display:inline;">
                                <input type="hidden" name="id" value="${employe.id}">
                                <button type="submit" name="action" value="delete" class="btn btn-outline-danger btn-sm">Supprimer</button>
                            </form>
                        </td>
                    </tr>
                </c:forEach>
            </tbody>
        </table>
    </div>

    <!-- Lien vers le script JavaScript de Bootstrap -->
    <script src="https://cdnjs.cloudflare.com/ajax/libs/bootstrap/5.3.0-alpha1/js/bootstrap.bundle.min.js"></script>
</body>
</html>