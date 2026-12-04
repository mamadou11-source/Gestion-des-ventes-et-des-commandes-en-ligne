package com.mycompany.site.avec.bd.projet_final.model;

/**
 *
 * @author hp
 */
import java.sql.Connection;
import java.sql.SQLException;

public class TestConnexion {

    public static void main(String[] args) {

        try (Connection connexion = ConfigBD.getConnection()) {

            System.out.println("Connexion à Oracle réussie !");
            System.out.println("Connexion : " + connexion.getMetaData().getURL());
        } catch (SQLException e) {

            System.out.println("Erreur de connexion : " + e.getMessage());

        }
    }
}