<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %> 
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Formulaire affeecter</title>
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/bootstrap/5.3.0-alpha1/css/bootstrap.min.css">
</head>
<body>
    <div class="container mt-5">
        <h2>
            <c:choose>
                <c:when test="${not empty affecter.id}">Modifier l'afféctation</c:when>
                <c:otherwise>Remplir l'infos de l'affectation</c:otherwise>
            </c:choose>
          
        </h2>

        <form action="AffecterServlet?action=valider" method="POST">
        
        
        
            <c:if test="${not empty affecter.id}">
                <input type="hidden" name="idAffectation" value="${affecter.id}">
            </c:if>
            
            <!-- Champ ID -->
            <div class="mb-3">
                <label for="edit-id" class="form-label" >code employé:</label>
                <select name="idEmp" class="form-control" required>
                   <c:forEach var="employe" items="${employeList}"  >
                      <option  value="${employe.id}" ${employe.id == affecter.employe.id? 'selected' : ''} >${employe.id} ${employe.codeEmp} ${employe.nom} </option>
                   </c:forEach>    
                </select>
         
         
            </div>
           
            <!-- Champ Nom -->
            <div class="mb-3">
                <label for="nom" class="form-label">code lieu</label>
                <select name="idLieu" class="form-control" required>
                   <c:forEach var="lieu" items="${lieuList}">
                      <option  value="${lieu.id}" ${lieu.id == affecter.lieu.id? 'selected' : ''} >${lieu.id} ${lieu.codeLieu} ${lieu.designation}</option>
                   </c:forEach>    
                </select>
               
            </div>

            <!-- Champ Poste -->
            <div class="mb-3">
                <label for="poste" class="form-label">Date d'affectation:</label>
                <input type="date" name="date"  value="${affecter.dateAffectation}" class="form-control" required >
            </div>

            <!-- Bouton de soumission -->
            <div class="mb-3">    
         
                           
                
                    <c:choose>
                        <c:when test="${not empty affecter.id}">
                           <button type="submit" name="action" value="modifier" class="btn btn-primary">
                             Modifier
                          </button>
                        </c:when>
                        <c:otherwise>
                           <button type="submit" name="action" value="valider" class="btn btn-primary">
                             Soumettre
                           </button>  
                        </c:otherwise>
                    </c:choose>
                    
            </div>
        </form>
    </div>

    <!-- Optionally include Bootstrap JS -->
    <script src="https://cdnjs.cloudflare.com/ajax/libs/bootstrap/5.3.0-alpha1/js/bootstrap.bundle.min.js"></script>
</body>
</html>
