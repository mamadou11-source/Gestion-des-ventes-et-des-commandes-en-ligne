<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="jakarta.tags.core"%>
<%@taglib prefix="mes-action-tags" tagdir="/WEB-INF/tags"%>

<mes-action-tags:modele-page title="Acheter">


    <c:choose>

        <c:when test="${empty sessionScope.idClient}">

            <p>Vous devez d'abord vous connecter pour accéder à cette page.</p>

        </c:when>

        <c:otherwise>

            <h2>Acheter un produit</h2>

            <p><span class="obligatoire">*</span> = requis</p>

            <c:if test="${not empty message}">
                <p class="succes">${message}</p>
            </c:if>

            <form action="${pageContext.request.contextPath}/AcheterServlet"
                  method="POST">

                <p>
                    Produit <span class="obligatoire">*</span> :

                    <select name="idProduit" data-post-request="On">

                        <option value="">-- Sélectionner un produit --</option>

                        <c:forEach var="produit" items="${listeProduits}">

                            <option value="${produit.idProduit}"
                                ${produit.idProduit == param.idProduit ? 'selected' : ''}>

                                ${produit.codeProduit} - ${produit.description}
                                (${produit.prixVente}$)

                            </option>

                        </c:forEach>

                    </select>

                    <c:if test="${not empty erreurs.idProduit}">
                        <span class="erreur"
                              data-error="failed validation process">
                            ${erreurs.idProduit}
                        </span>
                    </c:if>
                </p>

                <p>
                    Commentaires :

                    <textarea name="commentaires"
                              maxlength="200"
                              data-post-request="On">${param.commentaires}</textarea>

                    <c:if test="${not empty erreurs.commentaires}">
                        <span class="erreur"
                              data-error="failed validation process">
                            ${erreurs.commentaires}
                        </span>
                    </c:if>
                </p>

                <p>
                    Quantité <span class="obligatoire">*</span> :

                    <input type="number"
                           name="quantite"
                           min="1"
                           max="99"
                           step="1"
                           data-post-request="On"
                           value="${param.quantite}">

                    <c:if test="${not empty erreurs.quantite}">
                        <span class="erreur"
                              data-error="failed validation process">
                            ${erreurs.quantite}
                        </span>
                    </c:if>
                </p>

                <input type="submit" value="Acheter">

            </form>

        </c:otherwise>

    </c:choose>

</mes-action-tags:modele-page>