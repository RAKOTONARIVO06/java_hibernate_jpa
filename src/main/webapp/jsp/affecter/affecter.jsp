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
        <h1 class="mb-4">Affectation</h1>
        
        <!-- Lien pour ajouter un employé avec bouton stylisé -->
        <a href="AffecterServlet?action=affecterEmploye" class="btn btn-success mb-3">affecter</a>
        
        <table class="table table-bordered">
            <thead>
                <tr>
                    <th>Code Employé</th>
                    <th>Code Lieu</th>
                    <th>Date</th>
                    <th>Actions</th>
                </tr>
            </thead>
            <tbody>
                <c:forEach var="affecter" items="${affecterList}">
                    <tr>
                        <td><c:out value="${affecter.codeEmpl}"/></td>
                        <td><c:out value="${affecter.codeLieu}"/></td>
                        <td><c:out value="${affecter.dateAffectation}"/></td>
                        <td>
                            <!-- Bouton de modification avec style Bootstrap -->
                            <a href="AffecterServlet?action=modifierAffect&idAffect=${affecter.id}" class="btn btn-primary btn-sm">Modifier</a>

                            <!-- Formulaire de suppression -->
                            <form action="AffecterServlet" method="POST" style="display:inline;">
                                <input type="hidden" name="id" value="${affecter.id}">
                                <button type="submit" name="action" value="delete" class="btn btn-danger btn-sm">Supprimer</button>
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
