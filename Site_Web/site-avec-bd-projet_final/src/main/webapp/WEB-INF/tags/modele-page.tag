<%-- 
    Document   : modele-page
    Created on : Oct 1, 2026, 11:07:52 a.m.
    Author     : Alonso
--%>

<%@taglib prefix="mes-action-tags" tagdir="/WEB-INF/tags" %>

<%@tag description="page par default" pageEncoding="UTF-8" body-content="scriptless"%>

<%-- The list of normal or fragment attributes can be specified here: --%>
<%@attribute name="title" required="true"%>
<%@attribute name="bgColor" required="false"%>
 
<%-- any content can be specified here e.g.: --%>
<!DOCTPYE html>
<html>
    <head>
           <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
           <link rel="stylesheet" href="css/styles.css">
           <title>${title}</title>
    </head>
    <body class="${couleurFond}">
        <mes-action-tags:menu-navigation/>
        <jsp:doBody />
        Copyright LaSalle 2026
    </body>
</html>
