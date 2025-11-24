<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Gestion Employés</title>
    <!-- Lien vers le CSS de Bootstrap pour une meilleure mise en forme -->
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/bootstrap/5.3.0-alpha1/css/bootstrap.min.css">
    <style>
        .main-contain {
            padding: 20px;
        }
        .flex {
            display: flex;
            justify-content: space-between;
            margin-top: 20px;
        }
        .sidebar-container {
            width: 250px;
            background-color: #f8f9fa;
            border-radius: 8px;
            padding: 15px;
            box-shadow: 0 4px 6px rgba(0, 0, 0, 0.1);
        }
        .sidebar-container ul {
            list-style-type: none;
            padding: 0;
        }
        .sidebar-container li {
            margin-bottom: 10px;
        }
        .sidebar-container a {
            text-decoration: none;
            color: #007bff;
            font-weight: bold;
        }
        .sidebar-container a:hover {
            color: #0056b3;
        }
        .content-container {
            flex-grow: 1;
            background-color: white;
            padding: 20px;
            border-radius: 15px;
            box-shadow: 0 4px 6px rgba(0, 0, 0, 0.1);
        }
    </style>
</head>
<body>
    <div class="container">
        <h1 class="my-4">Gestion d'affectaion des Employéss</h1>

        <!-- Layout Flexbox pour une disposition réactive -->
        <div class="main-contain">
            <div class="flex">
                
                <!-- Sidebar avec des liens stylisés -->
                <div class="sidebar-container">
                    <ul>
                        <li><a href="EmployeServlet">Les employés</a></li>
                        <li><a href="LieuServlet?entity=lieu&action=showLieu">Lieu d'affectation</a></li>
                        <li><a href="AffecterServlet?entity=affecterEmployer&action=showaffecter">gerer l'affectation</a></li>
                    </ul>
                </div>
                
                <!-- Contenu principal, qui affiche le contenu importé -->
                <div class="content-container">
                    <c:import url="${content}"/>
                </div>
            </div>
        </div>
    </div>

    <!-- Lien vers le script JavaScript de Bootstrap -->
    <script src="https://cdnjs.cloudflare.com/ajax/libs/bootstrap/5.3.0-alpha1/js/bootstrap.bundle.min.js"></script>
</body>
</html>
