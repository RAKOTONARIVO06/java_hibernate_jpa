<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %> 
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Formulaire lieu</title>
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/bootstrap/5.3.0-alpha1/css/bootstrap.min.css">
</head>
<body>
    <div class="container mt-5">
        <h2>
            <c:choose>
                <c:when test="${not empty lieu.id}">Modifier l'infos d'un lieu</c:when>
                <c:otherwise>Remplir l'infos de lieu</c:otherwise>
            </c:choose>
        </h2>

        <form action="LieuServlet" method="POST">
            <!-- Champ ID -->
            <div class="mb-3">
                <label  class="form-label">Lieu :</label>
                <input type="text" name="codeLieu" value="${lieu.codeLieu}" required class="form-control" >
            </div>
            
            <!-- Champ Nom -->
            <div class="mb-3">
                <label for="nom" class="form-label">désignation:</label>
                <input type="text" name="design" value="${lieu.designation}" class="form-control" required placeholder="designation">
            </div>

            <!-- Champ Poste -->
            <div class="mb-3">
                <label for="poste" class="form-label">Province:</label>
                <input type="text" name="province" value="${lieu.province}" class="form-control" required placeholder="province">
            </div>

            <!-- Bouton de soumission -->
            <div class="mb-3">
               <c:choose>
                    <c:when test="${not empty lieu.id}">
                       <input type="hidden" name="id" value="${lieu.id}"> 
                        <button type="submit" name="action" value="modifier" class="btn btn-success">Valider la modification</button>
                    </c:when>
                    <c:otherwise>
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
