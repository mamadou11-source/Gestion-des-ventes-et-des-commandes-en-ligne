package com.mycompany.site.avec.bd.projet_final.controller;

import com.mycompany.site.avec.bd.projet_final.model.Commande;
import com.mycompany.site.avec.bd.projet_final.model.Commandes;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import java.math.BigDecimal;
import java.sql.Timestamp;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;

/**
 *
 * @author hp
 */

// Historique de révision
// DEVELOPPEUR/EUSE                 DATE         MESSAGE
// Mamadou Lamine Thiam (2521974)   2026-12-10   Ajout du message pour les visiteurs non connectés.

public class CommandesServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("idClient") == null) {

            request.setAttribute(
                    "erreur",
                    "Vous devez d'abord vous connecter pour accéder à vos commandes."
            );

            request.getRequestDispatcher("/WEB-INF/views/index.jsp")
                    .forward(request, response);

            return;
        }

        String idClient = session.getAttribute("idClient").toString();

        String action = request.getParameter("action");

        // Afficher le formulaire de modification
        if ("modifier".equals(action)) {

            String idCommande = request.getParameter("idCommande");

            Commandes commandesModel = new Commandes();
            Commande commande = commandesModel.selectOne(idCommande);

            if (commande != null
                    && idClient.equals(commande.getIdClient())) {

                request.setAttribute("commande", commande);

                request.getRequestDispatcher("/WEB-INF/views/modifierCommande.jsp")
                        .forward(request, response);

                return;
            }

            response.sendRedirect(request.getContextPath() + "/CommandesServlet");
            return;
        }

        String dateRecherche = request.getParameter("dateRecherche");

        Timestamp date = null;

        if (dateRecherche != null && !dateRecherche.isEmpty()) {

            try {

                LocalDate dateSaisie = LocalDate.parse(dateRecherche);
                date = Timestamp.valueOf(dateSaisie.atStartOfDay());

            } catch (DateTimeParseException e) {

                date = null;
            }
        }

        Commandes commandesModel = new Commandes();

        List<Commande> listeCommandes =
                commandesModel.recherche(idClient, date);

        request.setAttribute("listeCommandes", listeCommandes);
        request.setAttribute("dateRecherche", dateRecherche);

        request.getRequestDispatcher("/WEB-INF/views/commandes.jsp")
                .forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("idClient") == null) {

            request.setAttribute(
                    "erreur",
                    "Vous devez d'abord vous connecter pour accéder à vos commandes."
            );

            request.getRequestDispatcher("/WEB-INF/views/index.jsp")
                    .forward(request, response);

            return;
        }

        String idClient = session.getAttribute("idClient").toString();
        String idCommande = request.getParameter("idCommande");
        String action = request.getParameter("action");

        Commandes commandesModel = new Commandes();

        if (idCommande != null && !idCommande.isEmpty()) {

            Commande commande = commandesModel.selectOne(idCommande);

            if (commande != null
                    && idClient.equals(commande.getIdClient())) {

                // Modifier une commande
                if ("modifier".equals(action)) {

                    commande.setQuantite(
                            Integer.parseInt(request.getParameter("quantite"))
                    );

                    commande.setPrixVente(
                            new BigDecimal(request.getParameter("prixVente"))
                    );

                    commande.setCommentaires(
                            request.getParameter("commentaires")
                    );

                    commandesModel.update(commande);

                } else {

                    // Supprimer une commande
                    commandesModel.delete(idCommande);
                }
            }
        }

        response.sendRedirect(request.getContextPath() + "/CommandesServlet");
    }
}