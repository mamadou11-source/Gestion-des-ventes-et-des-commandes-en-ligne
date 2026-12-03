<%-- 
    Document   : index
    Created on : 2 déc. 2026, 09:32:20
    Author     : hp
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<mes-action-tags:modele-page  title="Accueil5">
   <form action="${pageContext.request.contextPath}/EnregistrementServlet"
          method="POST">
        <p>
            Prénom: <input type="text" name="prenom" value="${Client.prenom}">
        <c:if test="${not empty erreurs.prenom}">
            <span style="color: red;">${erreurs.prenom}</span>
        </c:if><%--utiliser CSS--%>
             </p>
             <input type="submit">
    </form>
    </mes-action-tags:modele-page>
