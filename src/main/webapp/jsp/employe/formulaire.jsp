<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %> 
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Formulaire Employé</title>
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/bootstrap/5.3.0-alpha1/css/bootstrap.min.css">
</head>
<body>
    <div class="container mt-5">
        <h2>
            <c:choose>
                <c:when test="${not empty employes.codeEmp}">Modifier un Employé</c:when>
                <c:otherwise>Formulaire d'Insertion d'Employé</c:otherwise>
            </c:choose>
        </h2>

        <form action="EmployeServlet" method="POST">
            <!-- Champ ID -->
            <div class="mb-3">
                <label for="edit-id" class="form-label" >code employé:</label>
                <input type="text" id="edit-id" name="codeEmp" value="${employes.codeEmp}" class="form-control" placeholder="Entrer l'identifiant" >
            </div>
            
            <!-- Champ Nom -->
            <div class="mb-3">
                <label for="nom" class="form-label">Nom:</label>
                <input type="text" name="nom" id="nom" value="${employes.nom}" class="form-control" required placeholder="Entrer le nom">
            </div>

            <!-- Champ Poste -->
            <div class="mb-3">
                <label for="poste" class="form-label">Poste:</label>
                <input type="text" name="poste" id="poste" value="${employes.poste}" class="form-control" required placeholder="Entrer le poste">
            </div>

            <!-- Bouton de soumission -->
            <div class="mb-3">
                <c:choose>
                    <c:when test="${not empty employes.codeEmp}">
                        <input type="hidden" name="id" value="${employes.id}">
                        <button type="submit" name="action" value="modifier" class="btn btn-success">Valider la modification</button>
                    </c:when>
                    <c:otherwise>
                         <input type="hidden" >
                        <button type="submit" name="action" value="valider" class="btn btn-primary">Soumettre</button>
                    </c:otherwise>
                </c:choose>
            </div>
        </form>
    </div>

    <!-- Optionally include Bootstrap JS -->
    <script src="https://cdnjs.cloudflare.com/ajax/libs/bootstrap/5.3.0-alpha1/js/bootstrap.bundle.min.js"></script>
</body>
</html>
