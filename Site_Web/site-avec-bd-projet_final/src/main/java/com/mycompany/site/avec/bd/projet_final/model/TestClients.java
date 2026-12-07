package com.mycompany.site.avec.bd.projet_final.model;

import java.math.BigDecimal;
import java.util.List;

// Classe permettant de tester les opérations CRUD de CLIENTS
public class TestClients {

    public static void main(String[] args) {

        Clients clientsDAO = new Clients();

        // TEST 1 : SELECT ALL - Afficher tous les clients

        System.out.println("===== TEST SELECT ALL =====");

        List<Client> listeClients = clientsDAO.selectAll();

        for (Client c : listeClients) {
            System.out.println(
                    c.getIdClient() + " - "
                    + c.getPrenom() + " "
                    + c.getNom() + " - "
                    + c.getUtilisateur()
            );
        }
        
        // TEST 2 : INSERT - Ajouter un client
        System.out.println("\n===== TEST INSERT =====");

        Client nouveauClient = new Client();

        nouveauClient.setPrenom("Test");
        nouveauClient.setNom("Client");
        nouveauClient.setAdresse("123 rue de test");
        nouveauClient.setVille("Montreal");
        nouveauClient.setProvince("Quebec");
        nouveauClient.setCodePostal("H1A1A1");
        nouveauClient.setUtilisateur("TESTCLIENT001");
        nouveauClient.setMotDePasse("Test123!");
        nouveauClient.setPhoto(null);
        nouveauClient.setNationalite("Canadienne");
        nouveauClient.setPoids(new BigDecimal("70.50"));
        nouveauClient.setTemperature(new BigDecimal("36.50"));

        clientsDAO.insert(nouveauClient);

        System.out.println("Client ajouté avec succès !");

        // TEST 3 : SELECT ONE - Rechercher un client

        System.out.println("\n===== TEST SELECT ONE =====");

        Client client = clientsDAO.selectAll()
                .stream()
                .filter(c -> "TESTCLIENT001".equals(c.getUtilisateur()))
                .findFirst()
                .orElse(null);

        if (client != null) {

            Client clientRecherche = clientsDAO.selectOne(
                    client.getIdClient()
            );

            if (clientRecherche != null) {
                System.out.println(
                        clientRecherche.getIdClient() + " - "
                        + clientRecherche.getPrenom() + " "
                        + clientRecherche.getNom() + " - "
                        + clientRecherche.getUtilisateur()
                );
            }

        } else {
            System.out.println("Client TESTCLIENT001 introuvable.");
        }

        // TEST 4 : UPDATE - Modifier un client

        System.out.println("\n===== TEST UPDATE =====");

        if (client != null) {

            client.setPrenom("Test Modifié");
            client.setVille("Laval");

            clientsDAO.update(client);

            System.out.println("Client modifié avec succès !");
        }

        // TEST 5 : DELETE - Supprimer un client

        System.out.println("\n===== TEST DELETE =====");

        if (client != null) {

            clientsDAO.delete(client.getIdClient());

            System.out.println("Client supprimé avec succès !");

        } else {
            System.out.println("Client TESTCLIENT001 introuvable.");
        }
    }
}
