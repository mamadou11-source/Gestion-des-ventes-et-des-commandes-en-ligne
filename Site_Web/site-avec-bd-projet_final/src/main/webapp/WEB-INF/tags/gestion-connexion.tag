<%-- 
    Document   : gestion-connexion
    Created on : 7 déc. 2026, 03:30:40
    Author     : hp
--%>

<%@tag description="Gestion de la connexion et de la déconnexion" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="jakarta.tags.core"%>

<c:choose>
    <c:when test="${empty sessionScope.idClient}">

        <c:if test="${not empty erreur}">
            <p class="erreur"><c:out value="${erreur}"/></p>
        </c:if>

        <form action="${pageContext.request.contextPath}/ConnexionServlet"
              method="POST">

            <p>
                Utilisateur :
                <input type="text" name="utilisateur_POST_DATA" required>
            </p>

            <p>
                Mot de passe :
                <input type="password" name="motDePasse_POST_DATA" required>
            </p>

            <input type="submit" value="Se connecter">

            <p>
                Nouveau client ?
                <a href="${pageContext.request.contextPath}/EnregistrementServlet">
                    Créer un compte
                </a>
            </p>

        </form>
    </c:when>

    <c:otherwise>

        <img src="${pageContext.request.contextPath}/PhotoServlet"
             alt="Photo du client"
             width="100"
             height="100">

        <p>
            Bienvenue
            <c:out value="${sessionScope.client.prenom}"/>
            <c:out value="${sessionScope.client.nom}"/>
        </p>

        <form action="${pageContext.request.contextPath}/DeconnexionServlet"
              method="POST">

            <input type="submit" value="Déconnexion">

        </form>

    </c:otherwise>
</c:choose>