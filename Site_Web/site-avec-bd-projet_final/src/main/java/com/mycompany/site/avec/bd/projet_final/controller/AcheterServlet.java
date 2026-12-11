package com.mycompany.site.avec.bd.projet_final.controller;

import com.mycompany.site.avec.bd.projet_final.model.Commande;
import com.mycompany.site.avec.bd.projet_final.model.Commandes;
import com.mycompany.site.avec.bd.projet_final.model.Produit;
import com.mycompany.site.avec.bd.projet_final.model.Produits;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class AcheterServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("idClient") == null) {
            request.getRequestDispatcher("/WEB-INF/views/acheter.jsp")
                    .forward(request, response);
            return;
        }

        Produits produits = new Produits();
        List<Produit> listeProduits = produits.selectAll();

        request.setAttribute("listeProduits", listeProduits);

        request.getRequestDispatcher("/WEB-INF/views/acheter.jsp")
                .forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("idClient") == null) {
            doGet(request, response);
            return;
        }

        Map<String, String> erreurs = new HashMap<>();

        String idClient = session.getAttribute("idClient").toString();
        String idProduit = request.getParameter("idProduit");
        String quantiteTexte = request.getParameter("quantite");
        String commentaires = request.getParameter("commentaires");

        int quantite = 0;

        if (idProduit == null || idProduit.isEmpty()) {
            erreurs.put("idProduit", "Veuillez sélectionner un produit.");
        }

        try {
            quantite = Integer.parseInt(quantiteTexte);

            if (quantite < 1 || quantite > 99) {
                erreurs.put("quantite", "La quantité doit être entre 1 et 99.");
            }

        } catch (NumberFormatException e) {
            erreurs.put("quantite", "Veuillez saisir une quantité valide.");
        }

        if (commentaires != null && commentaires.length() > 200) {
            erreurs.put("commentaires", "Maximum 200 caractères.");
        }

        Produit produit = null;

        if (!erreurs.containsKey("idProduit")) {
            produit = new Produits().selectOne(idProduit);

            if (produit == null) {
                erreurs.put("idProduit", "Le produit sélectionné est invalide.");
            }
        }

        if (!erreurs.isEmpty()) {

            request.setAttribute("erreurs", erreurs);
            request.setAttribute("listeProduits", new Produits().selectAll());

            request.getRequestDispatcher("/WEB-INF/views/acheter.jsp")
                    .forward(request, response);

            return;
        }

        Commande commande = new Commande();

        commande.setIdClient(idClient);
        commande.setIdProduit(idProduit);
        commande.setQuantite(quantite);
        commande.setPrixVente(produit.getPrixVente());
        commande.setCommentaires(commentaires);

        new Commandes().insert(commande);

        response.sendRedirect(request.getContextPath() + "/CommandesServlet");
    }
}