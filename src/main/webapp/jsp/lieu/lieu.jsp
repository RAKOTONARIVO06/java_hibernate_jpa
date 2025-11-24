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
        <h1 class="mb-4">Gestion des lieu</h1>
        
        <!-- Lien pour ajouter un employé avec bouton stylisé -->
        <a href="LieuServlet?action=addLieu" class="btn btn-success mb-3">Ajouter un lieu</a>
        
        <table class="table table-bordered">
            <thead>
                <tr>
                    <th>Code</th>
                    <th>Designation</th>
                    <th>Province</th>
                    <th>Actions</th>
                </tr>
            </thead>
            <tbody>
                <c:forEach var="lieu" items="${lieuList}">
                    <tr>
                        <td><c:out value="${lieu.codeLieu}"/></td>
                        <td><c:out value="${lieu.designation}"/></td>
                        <td><c:out value="${lieu.province}"/></td>
                        <td>
                            <!-- Bouton de modification avec style Bootstrap -->
                            <a href="LieuServlet?action=modifierLieu&id=${lieu.id}" class="btn btn-primary btn-sm">Modifier</a>

                            <!-- Formulaire de suppression -->
                            <form action="LieuServlet" method="POST" style="display:inline;">
                                <input type="hidden" name="codeLieu" value="${lieu.id}">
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
