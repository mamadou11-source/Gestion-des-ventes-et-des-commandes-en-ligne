<%-- 
    Document   : modifierCommande
    Created on : 11 déc. 2026, 03:30:11
    Author     : hp
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="jakarta.tags.core"%>
<%@taglib prefix="mes-action-tags" tagdir="/WEB-INF/tags"%>

<mes-action-tags:modele-page title="Modifier une commande">

    <h2>Modifier une commande</h2>

    <form action="${pageContext.request.contextPath}/CommandesServlet" method="POST">

        <input type="hidden" name="action" value="modifier">

        <input type="hidden"
               name="idCommande"
               value="<c:out value='${commande.idCommande}'/>">

        <p>
            Quantité :
            <input type="number"
                   name="quantite"
                   min="1"
                   value="<c:out value='${commande.quantite}'/>"
                   required>
        </p>

        <p>
            Prix de vente :
            <input type="number"
                   name="prixVente"
                   step="0.01"
                   min="0"
                   value="<c:out value='${commande.prixVente}'/>"
                   required>
        </p>

        <p>
            Commentaires :
            <textarea name="commentaires"><c:out value="${commande.commentaires}"/></textarea>
        </p>

        <input type="submit" value="Enregistrer les modifications">

    </form>

    <a href="${pageContext.request.contextPath}/CommandesServlet">
        Annuler
    </a>

</mes-action-tags:modele-page>