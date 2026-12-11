<%-- 
    Document   : menu-navigation
    Created on : Oct 7, 2026
    Author     : hp
--%>

<%@tag description="Menu de navigation" pageEncoding="UTF-8"%>

<nav>
    <a href="${pageContext.request.contextPath}/">Accueil</a>
    <a href="${pageContext.request.contextPath}/AcheterServlet">Acheter</a>
     <a href="${pageContext.request.contextPath}/CommandesServlet">Commandes</a>    
     <a href="${pageContext.request.contextPath}/CompteServlet">Mon compte</a>
</nav>