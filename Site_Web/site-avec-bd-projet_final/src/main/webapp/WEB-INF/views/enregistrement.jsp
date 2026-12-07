<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="jakarta.tags.core"%>
<%@taglib prefix="mes-action-tags" tagdir="/WEB-INF/tags"%>

<mes-action-tags:modele-page title="Inscription">
<c:if test="${not empty message}">
    <p class="succes">${message}</p>
</c:if>
    
    <p><span class="obligatoire">*</span> = requis</p>

    <form action="${pageContext.request.contextPath}/EnregistrementServlet"
          method="POST"
          enctype="multipart/form-data">

        <input type="hidden" name="validation"
               value="Validated POST entry">

        <p>
            Prénom <span class="obligatoire">*</span> :
            <input type="text" name="prenom" value="${client.prenom}">
            <c:if test="${not empty erreurs.prenom}">
                <span class="erreur">${erreurs.prenom}</span>
            </c:if>
        </p>

        <p>
            Nom <span class="obligatoire">*</span> :
            <input type="text" name="nom" value="${client.nom}">
            <c:if test="${not empty erreurs.nom}">
                <span class="erreur">${erreurs.nom}</span>
            </c:if>
        </p>

        <p>
            Adresse <span class="obligatoire">*</span> :
            <input type="text" name="adresse" value="${client.adresse}">
            <c:if test="${not empty erreurs.adresse}">
                <span class="erreur">${erreurs.adresse}</span>
            </c:if>
        </p>

        <p>
            Ville <span class="obligatoire">*</span> :
            <input type="text" name="ville" value="${client.ville}">
            <c:if test="${not empty erreurs.ville}">
                <span class="erreur">${erreurs.ville}</span>
            </c:if>
        </p>

        <p>
            Province :
            <input type="text" name="province" value="${client.province}">
        </p>

        <p>
            Code postal <span class="obligatoire">*</span> :
            <input type="text" name="codePostal" value="${client.codePostal}">
            <c:if test="${not empty erreurs.codePostal}">
                <span class="erreur">${erreurs.codePostal}</span>
            </c:if>
        </p>

        <p>
            Utilisateur <span class="obligatoire">*</span> :
            <input type="text" name="utilisateur" value="${client.utilisateur}">
            <c:if test="${not empty erreurs.utilisateur}">
                <span class="erreur">${erreurs.utilisateur}</span>
            </c:if>
        </p>

        <p>
            Mot de passe <span class="obligatoire">*</span> :
            <input type="password" name="motDePasse">
            <c:if test="${not empty erreurs.motDePasse}">
                <span class="erreur">${erreurs.motDePasse}</span>
            </c:if>
        </p>

        <p>
            Image <span class="obligatoire">*</span> :
            <input type="file" name="photo" accept="image/*">
            <c:if test="${not empty erreurs.photo}">
                <span class="erreur">${erreurs.photo}</span>
            </c:if>
        </p>

        <input type="submit" value="Sauvegarder">

    </form>

</mes-action-tags:modele-page>