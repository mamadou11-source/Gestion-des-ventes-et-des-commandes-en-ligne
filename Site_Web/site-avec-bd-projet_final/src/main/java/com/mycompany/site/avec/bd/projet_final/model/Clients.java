package com.mycompany.site.avec.bd.projet_final.model;

import java.sql.Connection;
import java.sql.CallableStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;
import oracle.jdbc.OracleTypes;

// Gère les opérations sur la table CLIENTS
public class Clients {

    // Récupère tous les clients avec la fonction Oracle
    public List<Client> selectAll() {

        List<Client> clients = new ArrayList<>();

        String sql = "{? = call CLIENTS_SELECT_ALL()}";

        try (Connection cn = ConfigBD.getConnection();
             CallableStatement cs = cn.prepareCall(sql)) {

            cs.registerOutParameter(1, OracleTypes.CURSOR);
            cs.execute();

            try (ResultSet rs = (ResultSet) cs.getObject(1)) {

                while (rs.next()) {

                    Client client = new Client();

                    client.setIdClient(bytesToHex(rs.getBytes("ID_CLIENT")));
                    client.setPrenom(rs.getString("PRENOM"));
                    client.setNom(rs.getString("NOM"));
                    client.setAdresse(rs.getString("ADRESSE"));
                    client.setVille(rs.getString("VILLE"));
                    client.setProvince(rs.getString("PROVINCE"));
                    client.setCodePostal(rs.getString("CODE_POSTAL"));
                    client.setUtilisateur(rs.getString("UTILISATEUR"));
                    client.setMotDePasse(rs.getString("MOT_DE_PASSE"));
                    client.setPhoto(rs.getBytes("PHOTO"));
                    client.setNationalite(rs.getString("NATIONALITE"));
                    client.setPoids(rs.getBigDecimal("POIDS"));
                    client.setTemperature(rs.getBigDecimal("TEMPERATURE"));
                    client.setUtcDrift(rs.getTimestamp("UTC_DRIFT"));
                    client.setDateCreation(rs.getTimestamp("DATE_CREATION"));
                    client.setDateModification(rs.getTimestamp("DATE_MODIFICATION"));

                    clients.add(client);
                }
            }

        } catch (SQLException e) {
            throw new RuntimeException("Erreur lors de la récupération des clients", e);
        }

        return clients;
    }

    // Récupère un client à partir de son identifiant
    public Client selectOne(String idClient) {

        String sql = "{? = call CLIENTS_SELECT_ONE(?)}";

        try (Connection cn = ConfigBD.getConnection();
             CallableStatement cs = cn.prepareCall(sql)) {

            cs.registerOutParameter(1, OracleTypes.CURSOR);
            cs.setBytes(2, hexToBytes(idClient));

            cs.execute();

            try (ResultSet rs = (ResultSet) cs.getObject(1)) {

                if (rs.next()) {

                    Client client = new Client();

                    client.setIdClient(bytesToHex(rs.getBytes("ID_CLIENT")));
                    client.setPrenom(rs.getString("PRENOM"));
                    client.setNom(rs.getString("NOM"));
                    client.setAdresse(rs.getString("ADRESSE"));
                    client.setVille(rs.getString("VILLE"));
                    client.setProvince(rs.getString("PROVINCE"));
                    client.setCodePostal(rs.getString("CODE_POSTAL"));
                    client.setUtilisateur(rs.getString("UTILISATEUR"));
                    client.setMotDePasse(rs.getString("MOT_DE_PASSE"));
                    client.setPhoto(rs.getBytes("PHOTO"));
                    client.setNationalite(rs.getString("NATIONALITE"));
                    client.setPoids(rs.getBigDecimal("POIDS"));
                    client.setTemperature(rs.getBigDecimal("TEMPERATURE"));
                    client.setUtcDrift(rs.getTimestamp("UTC_DRIFT"));
                    client.setDateCreation(rs.getTimestamp("DATE_CREATION"));
                    client.setDateModification(rs.getTimestamp("DATE_MODIFICATION"));

                    return client;
                }
            }

        } catch (SQLException e) {
            throw new RuntimeException("Erreur lors de la récupération du client", e);
        }

        return null;
    }

    // Ajoute un nouveau client avec la procédure Oracle
    public void insert(Client client) {

        String sql = "{call CLIENTS_INSERT(?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)}";

        try (Connection cn = ConfigBD.getConnection();
             CallableStatement cs = cn.prepareCall(sql)) {

            cs.setString(1, client.getPrenom());
            cs.setString(2, client.getNom());
            cs.setString(3, client.getAdresse());
            cs.setString(4, client.getVille());
            cs.setString(5, client.getProvince());
            cs.setString(6, client.getCodePostal());
            cs.setString(7, client.getUtilisateur());
            cs.setString(8, client.getMotDePasse());
            cs.setBytes(9, client.getPhoto());
            cs.setString(10, client.getNationalite());
            cs.setBigDecimal(11, client.getPoids());
            cs.setBigDecimal(12, client.getTemperature());

            cs.execute();

        } catch (SQLException e) {
            throw new RuntimeException("Erreur lors de l'ajout du client", e);
        }
    }

    // Modifie les informations d'un client avec la procédure Oracle
    public void update(Client client) {

        String sql = "{call CLIENTS_UPDATE(?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)}";

        try (Connection cn = ConfigBD.getConnection();
             CallableStatement cs = cn.prepareCall(sql)) {

            cs.setBytes(1, hexToBytes(client.getIdClient()));
            cs.setString(2, client.getPrenom());
            cs.setString(3, client.getNom());
            cs.setString(4, client.getAdresse());
            cs.setString(5, client.getVille());
            cs.setString(6, client.getProvince());
            cs.setString(7, client.getCodePostal());
            cs.setString(8, client.getUtilisateur());
            cs.setString(9, client.getMotDePasse());
            cs.setBytes(10, client.getPhoto());
            cs.setString(11, client.getNationalite());
            cs.setBigDecimal(12, client.getPoids());
            cs.setBigDecimal(13, client.getTemperature());

            cs.execute();

        } catch (SQLException e) {
            throw new RuntimeException("Erreur lors de la modification du client", e);
        }
    }

    // Supprime un client avec la procédure Oracle
    public void delete(String idClient) {

        String sql = "{call CLIENTS_DELETE(?)}";

        try (Connection cn = ConfigBD.getConnection();
             CallableStatement cs = cn.prepareCall(sql)) {

            cs.setBytes(1, hexToBytes(idClient));

            cs.execute();

        } catch (SQLException e) {
            throw new RuntimeException("Erreur lors de la suppression du client", e);
        }
    }

    // Récupère le mot de passe associé à un nom d'utilisateur
    public String connexion(String utilisateur) {

        String sql = "{call CONNEXION(?, ?)}";

        try (Connection cn = ConfigBD.getConnection();
             CallableStatement cs = cn.prepareCall(sql)) {

            cs.setString(1, utilisateur);
            cs.registerOutParameter(2, Types.VARCHAR);

            cs.execute();

            return cs.getString(2);

        } catch (SQLException e) {
            throw new RuntimeException(
                    "Erreur lors de la vérification de la connexion", e
            );
        }
    }

    // Vérifie les identifiants et récupère toutes les informations du client
    public Client connexion(String utilisateur, String motDePasse) {

        String motDePasseEnregistre = connexion(utilisateur);

        if (!PasswordUtil.verify(motDePasse, motDePasseEnregistre)) {
            return null;
        }

        for (Client client : selectAll()) {
            if (client.getUtilisateur().equals(utilisateur)) {
                return client;
            }
        }

        return null;
    }

    // Convertit un identifiant hexadécimal en tableau de bytes
    private byte[] hexToBytes(String hex) {

        int longueur = hex.length();
        byte[] resultat = new byte[longueur / 2];

        for (int i = 0; i < longueur; i += 2) {
            resultat[i / 2] = (byte) Integer.parseInt(hex.substring(i, i + 2), 16);
        }

        return resultat;
    }

    // Convertit un tableau de bytes en identifiant hexadécimal
    private String bytesToHex(byte[] bytes) {

        StringBuilder resultat = new StringBuilder();

        for (byte b : bytes) {
            resultat.append(String.format("%02X", b));
        }

        return resultat.toString();
    }
}
