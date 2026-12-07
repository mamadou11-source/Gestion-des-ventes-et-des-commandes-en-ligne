<%-- 
    Document   : connexion
    Created on : 7 déc. 2026, 03:28:23
    Author     : hp
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="jakarta.tags.core"%>
<%@taglib prefix="mes-action-tags" tagdir="/WEB-INF/tags"%>

<mes-action-tags:modele-page title="Connexion">

    <h2>Connexion</h2>

    <c:if test="${not empty erreur}">
        <p class="erreur">${erreur}</p>
    </c:if>

    <form action="${pageContext.request.contextPath}/ConnexionServlet"
          method="POST">

        <p>
            Nom d'utilisateur :
            <input type="text" name="utilisateur" required>
        </p>

        <p>
            Mot de passe :
            <input type="password" name="motDePasse" required>
        </p>

        <input type="submit" value="Se connecter">

    </form>

</mes-action-tags:modele-page>
