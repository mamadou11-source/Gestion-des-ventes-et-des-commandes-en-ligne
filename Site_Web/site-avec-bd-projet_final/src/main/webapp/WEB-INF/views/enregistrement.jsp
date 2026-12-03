<%-- 
    Document   : index
    Created on : 2 déc. 2026, 09:32:20
    Author     : hp
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<mes-action-tags:modele-page  title="Accueil5">
   <form action="${pageContext.request.contextPath}/EnregistrementServlet"
          methode="POST">
        <p>
            Prénom: <input type="text" name="prenom" value="$Client.prenom">
             </p>
             <input type="submit">
    </form>
    </mes-action-tags:modele-page>
