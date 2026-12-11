<%-- 
    Document   : modele-page
    Created on : dec 10, 2026
    Author     : hp
--%>
<%@taglib prefix="c" uri="jakarta.tags.core"%>
<%@taglib prefix="mes-action-tags" tagdir="/WEB-INF/tags" %>

<%@tag description="page par default" pageEncoding="UTF-8" body-content="scriptless"%>

<%-- Attributs de la page --%>
<%@attribute name="title" required="true"%>
<%@attribute name="bgColor" required="false"%>

<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <link rel="stylesheet" href="${pageContext.request.contextPath}/css/styles.css">
        <title><c:out value="${title}"/></title>
    </head>

    <body class="${bgColor}">
        <mes-action-tags:menu-navigation/>
        <mes-action-tags:gestion-connexion/>

        <jsp:doBody />

        <footer>
            Copyright LaSalle 2026
        </footer>
    </body>
</html>
