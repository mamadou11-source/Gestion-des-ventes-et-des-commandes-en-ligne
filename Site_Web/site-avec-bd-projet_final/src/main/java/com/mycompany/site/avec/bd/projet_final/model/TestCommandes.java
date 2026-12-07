package com.mycompany.site.avec.bd.projet_final.model;

import java.math.BigDecimal;
import java.util.List;

public class TestCommandes {

    public static void main(String[] args) {

        Commandes commandesDAO = new Commandes();
        Clients clientsDAO = new Clients();
        Produits produitsDAO = new Produits();

        try {

            // 1. Tester selectAll()
            System.out.println("===== TEST SELECT ALL =====");

            List<Commande> listeCommandes = commandesDAO.selectAll();

            System.out.println("Nombre de commandes : " + listeCommandes.size());

            // Récupérer un client et un produit existants
            List<Client> listeClients = clientsDAO.selectAll();
            List<Produit> listeProduits = produitsDAO.selectAll();

            if (listeClients.isEmpty() || listeProduits.isEmpty()) {
                System.out.println("Il faut au moins un client et un produit.");
                return;
            }

            Client client = listeClients.get(0);
            Produit produit = listeProduits.get(0);

            // 2. Tester insert()
            System.out.println("\n===== TEST INSERT =====");

            String commentaireTest = "TEST_COMMANDE_" + System.currentTimeMillis();

            Commande nouvelleCommande = new Commande();

            nouvelleCommande.setIdClient(client.getIdClient());
            nouvelleCommande.setIdProduit(produit.getIdProduit());
            nouvelleCommande.setQuantite(1);
            nouvelleCommande.setPrixVente(new BigDecimal("39.99"));
            nouvelleCommande.setCommentaires(commentaireTest);

            commandesDAO.insert(nouvelleCommande);

            System.out.println("Commande insérée.");

            // Retrouver la commande insérée
            Commande commandeTest = commandesDAO.selectAll()
                    .stream()
                    .filter(c -> commentaireTest.equals(c.getCommentaires()))
                    .findFirst()
                    .orElse(null);

            if (commandeTest == null) {
                System.out.println("Commande de test introuvable.");
                return;
            }

            String idCommande = commandeTest.getIdCommande();

            System.out.println("ID de la commande : " + idCommande);

            // 3. Tester selectOne()
            System.out.println("\n===== TEST SELECT ONE =====");

            Commande commandeTrouvee = commandesDAO.selectOne(idCommande);

            if (commandeTrouvee != null) {
                System.out.println("Commande trouvée : " + commandeTrouvee.getCommentaires());
                System.out.println("Sous-total : " + commandeTrouvee.getSousTotal());
                System.out.println("Montant des taxes : " + commandeTrouvee.getMontantTaxes());
                System.out.println("Total : " + commandeTrouvee.getTotal());
            } else {
                System.out.println("Commande introuvable.");
            }

            // 4. Tester update()
            System.out.println("\n===== TEST UPDATE =====");

            commandeTest.setQuantite(2);
            commandeTest.setCommentaires("TEST_COMMANDE_MODIFIEE");

            commandesDAO.update(commandeTest);

            Commande commandeModifiee = commandesDAO.selectOne(idCommande);

            System.out.println("Nouvelle quantité : " + commandeModifiee.getQuantite());
            System.out.println("Nouveau commentaire : " + commandeModifiee.getCommentaires());
            System.out.println("Nouveau sous-total : " + commandeModifiee.getSousTotal());
            System.out.println("Nouveau montant des taxes : " + commandeModifiee.getMontantTaxes());
            System.out.println("Nouveau total : " + commandeModifiee.getTotal());

            // 5. Tester recherche()
            System.out.println("\n===== TEST RECHERCHE =====");

            List<Commande> commandesClient = commandesDAO.recherche(
                    client.getIdClient(), null);

            System.out.println("Commandes trouvées pour le client : "
                    + commandesClient.size());

            // 6. Tester delete()
            System.out.println("\n===== TEST DELETE =====");

            commandesDAO.delete(idCommande);

            System.out.println("Commande supprimée.");

            System.out.println("\n===== FIN DES TESTS =====");

        } catch (Exception e) {
            System.out.println("Erreur pendant les tests : " + e.getMessage());
            e.printStackTrace();
        }
    }
}
