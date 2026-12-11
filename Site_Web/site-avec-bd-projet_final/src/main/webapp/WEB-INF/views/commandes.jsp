<%-- 
    Document   : commandes
    Created on : 10 déc. 2026, 11:18:35
    Author     : hp
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="jakarta.tags.core"%>
<%@taglib prefix="fmt" uri="jakarta.tags.fmt"%>
<%@taglib prefix="mes-action-tags" tagdir="/WEB-INF/tags"%>

<mes-action-tags:modele-page title="Mes commandes">

    <c:choose>

        <c:when test="${empty sessionScope.idClient}">

            <p>Vous devez d'abord vous connecter pour consulter vos commandes.</p>

        </c:when>

        <c:otherwise>

            <h2>Mes commandes</h2>

            <%-- Formulaire de recherche par date --%>
            <form action="${pageContext.request.contextPath}/CommandesServlet" method="GET">

                <p>
                    Rechercher les commandes pour cette date ou après :

                    <input type="date"
                           name="dateRecherche"
                           value="<c:out value='${dateRecherche}'/>">

                    <input type="submit" value="Rechercher">
                </p>

            </form>

            <c:choose>

                <c:when test="${empty listeCommandes}">

                    <p>Vous n'avez aucune commande à afficher.</p>

                </c:when>

                <c:otherwise>

                    <%-- Tableau des commandes --%>
                    <table border="1">

                        <thead>

                            <tr>
                                <th>Actions</th>
                                <th>Date</th>
                                <th>Code produit</th>
                                <th>Prénom</th>
                                <th>Nom</th>
                                <th>Ville</th>
                                <th>Commentaires</th>
                                <th>Prix</th>
                                <th>Qté</th>
                                <th>Sous-total</th>
                                <th>Taxes</th>
                                <th>Total</th>
                            </tr>

                        </thead>

                        <tbody>

                            <c:forEach var="commande" items="${listeCommandes}">

                                <tr>

                                    <%-- Actions sur la commande --%>
                                    <td>

                                        <%-- Modifier la commande --%>
                                        <form action="${pageContext.request.contextPath}/CommandesServlet"
                                              method="GET">

                                            <input type="hidden"
                                                   name="action"
                                                   value="modifier">

                                            <input type="hidden"
                                                   name="idCommande"
                                                   value="<c:out value='${commande.idCommande}'/>">

                                            <input type="submit" value="Modifier">

                                        </form>

                                        <%-- Supprimer la commande --%>
                                        <form action="${pageContext.request.contextPath}/CommandesServlet"
                                              method="POST">

                                            <input type="hidden"
                                                   name="idCommande"
                                                   value="<c:out value='${commande.idCommande}'/>">

                                            <c:if test="${not empty commande.commentaires and commande.commentaires.contains('dataX')}">

                                                <input type="hidden"
                                                       name="dataX"
                                                       value="<c:out value='${commande.commentaires}'/>">

                                            </c:if>

                                            <input type="submit" value="Supprimer">

                                        </form>

                                    </td>

                                    <%-- Date de création --%>
                                    <td>
                                        <fmt:formatDate
                                            value="${commande.dateCreation}"
                                            pattern="yyyy-MM-dd"/>
                                    </td>

                                    <%-- Informations sur le produit et le client --%>
                                    <td>
                                        <c:out value="${commande.codeProduit}"/>
                                    </td>

                                    <td>
                                        <c:out value="${commande.prenom}"/>
                                    </td>

                                    <td>
                                        <c:out value="${commande.nom}"/>
                                    </td>

                                    <td>
                                        <c:out value="${commande.ville}"/>
                                    </td>

                                    <td>
                                        <c:out value="${commande.commentaires}"/>
                                    </td>

                                    <%-- Prix de vente --%>
                                    <td>
                                        <fmt:formatNumber
                                            value="${commande.prixVente}"
                                            minFractionDigits="2"
                                            maxFractionDigits="2"/> $
                                    </td>

                                    <%-- Quantité --%>
                                    <td>
                                        <c:out value="${commande.quantite}"/>
                                    </td>

                                    <%-- Sous-total --%>
                                    <td>
                                        <fmt:formatNumber
                                            value="${commande.sousTotal}"
                                            minFractionDigits="2"
                                            maxFractionDigits="2"/> $
                                    </td>

                                    <%-- Taxes --%>
                                    <td>
                                        <fmt:formatNumber
                                            value="${commande.montantTaxes}"
                                            minFractionDigits="2"
                                            maxFractionDigits="2"/> $
                                    </td>

                                    <%-- Total --%>
                                    <td>
                                        <fmt:formatNumber
                                            value="${commande.total}"
                                            minFractionDigits="2"
                                            maxFractionDigits="2"/> $
                                    </td>

                                </tr>

                            </c:forEach>

                        </tbody>

                    </table>

                </c:otherwise>

            </c:choose>

        </c:otherwise>

    </c:choose>

</mes-action-tags:modele-page>