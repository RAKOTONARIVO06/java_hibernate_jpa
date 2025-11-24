$(document).ready(function() {
    // Rechercher une personne
    $('#search-person').on("input", function() {
        var value = $(this).val();
        console.log("voici le data:" + value);  // Affichage du texte saisi dans le champ de recherche

        $.ajax({
            url: "EmployeServlet",
            method: 'GET',
            data: {
                action: "search",
                search: value
            },
            success: function(response) {
                // Vide le corps du tableau avant d'ajouter les résultats
                $('#dataTable tbody').html('');

                // Affichage de la réponse dans la console pour déboguer
                console.log("Réponse reçue: ", response);

                // Vérifie si la réponse est un tableau
                if (Array.isArray(response)) {
                    // Parcours chaque employé dans la réponse
                    response.forEach(function(person) {
                        console.log("Person: ", person);  // Affichage de chaque employé dans la console

                        // Ajout des données dans le tableau
                        $('#dataTable tbody').append(
                            '<tr class="text-center">' +
                                '<td>' + person.codeEmp + '</td>' +
                                '<td>' + person.nom + '</td>' +
                                '<td>' + person.poste + '</td>' +
                                '<td>' +
                                    '<button class="edit-button btn btn-outline-primary" ' +
                                        'data-id="' + person.id + '" ' +
                                        'data-nom="' + person.nom + '" ' +
                                        'data-poste="' + person.poste + '">modifier</button>&nbsp;' +  // Mise à jour pour ne pas inclure des propriétés inexistantes
                                    '<button class="btn btn-outline-danger">supprimer</button>' +
                                '</td>' +
                            '</tr>'
                        );
                    });
                } else {
                    console.log("Réponse inattendue: ", response);  // Affiche la réponse si elle n'est pas un tableau
                }
            },
            error: function(xhr, status, error) {
                console.error("Erreur Ajax: " + status + " - " + error);  // Affiche les erreurs de requête Ajax
            }
        });
    });
});
