package com.mycompany.site.avec.bd.projet_final.model;

import java.math.BigDecimal;
import java.util.List;

// Classe permettant de tester les opérations CRUD de PRODUITS
public class TestProduits {

    public static void main(String[] args) {

        Produits produitsDAO = new Produits();

        // TEST 1 : SELECT ALL - Afficher tous les produits

        System.out.println("===== TEST SELECT ALL =====");

        List<Produit> listeProduits = produitsDAO.selectAll();

        for (Produit p : listeProduits) {
            System.out.println(
                    p.getIdProduit() + " - "
                    + p.getCodeProduit() + " - "
                    + p.getDescription() + " - "
                    + p.getPrixVente()
            );
        }

        // TEST 2 : INSERT - Ajouter un produit

        System.out.println("\n===== TEST INSERT =====");

        Produit nouveauProduit = new Produit();

        nouveauProduit.setCodeProduit("TEST001");
        nouveauProduit.setDescription("Produit de test");
        nouveauProduit.setPrixVente(new BigDecimal("29.99"));
        nouveauProduit.setPrixCoutant(new BigDecimal("15.00"));
        nouveauProduit.setBufferOracle(new BigDecimal("0.123456789"));

        produitsDAO.insert(nouveauProduit);

        System.out.println("Produit ajouté avec succès !");

    
        // TEST 3 : SELECT ONE - Rechercher un produit


        System.out.println("\n===== TEST SELECT ONE =====");

        Produit produit = produitsDAO.selectAll()
                .stream()
                .filter(p -> p.getCodeProduit().equals("TEST001"))
                .findFirst()
                .orElse(null);

        if (produit != null) {

            Produit produitRecherche = produitsDAO.selectOne(
                    produit.getIdProduit()
            );

            if (produitRecherche != null) {
                System.out.println(
                        produitRecherche.getCodeProduit() + " - "
                        + produitRecherche.getDescription() + " - "
                        + produitRecherche.getPrixVente()
                );
            }

        } else {
            System.out.println("Produit TEST001 introuvable.");
        }

        // TEST 4 : UPDATE - Modifier un produit

        System.out.println("\n===== TEST UPDATE =====");

        if (produit != null) {

            produit.setDescription("Produit de test modifié");
            produit.setPrixVente(new BigDecimal("39.99"));
            produit.setPrixCoutant(new BigDecimal("20.00"));

            produitsDAO.update(produit);

            System.out.println("Produit modifié avec succès !");
        }

        // TEST 5 : DELETE - Supprimer un produit

        System.out.println("\n===== TEST DELETE =====");

        if (produit != null) {

            produitsDAO.delete(produit.getIdProduit());

            System.out.println("Produit supprimé avec succès !");

        } else {
            System.out.println("Produit TEST001 introuvable.");
        }
    }
}