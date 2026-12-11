package com.mycompany.site.avec.bd.projet_final.model;

import java.sql.Connection;
import java.sql.CallableStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;
import oracle.jdbc.OracleTypes;

// Gère les opérations sur la table COMMANDES
public class Commandes {

    // Récupère toutes les commandes avec la fonction Oracle
    public List<Commande> selectAll() {

        List<Commande> commandes = new ArrayList<>();

        String sql = "{? = call COMMANDES_SELECT_ALL()}";

        try (Connection cn = ConfigBD.getConnection();
             CallableStatement cs = cn.prepareCall(sql)) {

            cs.registerOutParameter(1, OracleTypes.CURSOR);
            cs.execute();

            try (ResultSet rs = (ResultSet) cs.getObject(1)) {

                while (rs.next()) {

                    Commande commande = new Commande();

                    commande.setIdCommande(bytesToHex(rs.getBytes("ID_COMMANDE")));
                    commande.setIdClient(bytesToHex(rs.getBytes("ID_CLIENT")));
                    commande.setIdProduit(bytesToHex(rs.getBytes("ID_PRODUIT")));
                    commande.setQuantite(rs.getInt("QUANTITE"));
                    commande.setPrixVente(rs.getBigDecimal("PRIX_VENTE"));
                    commande.setCommentaires(rs.getString("COMMENTAIRES"));

                    commande.setSousTotal(rs.getBigDecimal("SOUS_TOTAL"));
                    commande.setMontantTaxes(rs.getBigDecimal("MONTANT_TAXES"));
                    commande.setTotal(rs.getBigDecimal("TOTAL"));
                    commande.setDateCreation(rs.getTimestamp("DATE_CREATION"));
                    commande.setDateModification(rs.getTimestamp("DATE_MODIFICATION"));

                    commandes.add(commande);
                }
            }

        } catch (SQLException e) {
            throw new RuntimeException("Erreur lors de la récupération des commandes", e);
        }

        return commandes;
    }

    // Récupère une commande à partir de son identifiant
    public Commande selectOne(String idCommande) {

        String sql = "{? = call COMMANDES_SELECT_ONE(?)}";

        try (Connection cn = ConfigBD.getConnection();
             CallableStatement cs = cn.prepareCall(sql)) {

            cs.registerOutParameter(1, OracleTypes.CURSOR);
            cs.setBytes(2, hexToBytes(idCommande));

            cs.execute();

            try (ResultSet rs = (ResultSet) cs.getObject(1)) {

                if (rs.next()) {

                    Commande commande = new Commande();

                    commande.setIdCommande(bytesToHex(rs.getBytes("ID_COMMANDE")));
                    commande.setIdClient(bytesToHex(rs.getBytes("ID_CLIENT")));
                    commande.setIdProduit(bytesToHex(rs.getBytes("ID_PRODUIT")));
                    commande.setQuantite(rs.getInt("QUANTITE"));
                    commande.setPrixVente(rs.getBigDecimal("PRIX_VENTE"));
                    commande.setCommentaires(rs.getString("COMMENTAIRES"));

                    commande.setSousTotal(rs.getBigDecimal("SOUS_TOTAL"));
                    commande.setMontantTaxes(rs.getBigDecimal("MONTANT_TAXES"));
                    commande.setTotal(rs.getBigDecimal("TOTAL"));
                    commande.setDateCreation(rs.getTimestamp("DATE_CREATION"));
                    commande.setDateModification(rs.getTimestamp("DATE_MODIFICATION"));

                    return commande;
                }
            }

        } catch (SQLException e) {
            throw new RuntimeException("Erreur lors de la récupération de la commande", e);
        }

        return null;
    }

    // Ajoute une nouvelle commande avec la procédure Oracle
    public void insert(Commande commande) {

        String sql = "{call COMMANDES_INSERT(?, ?, ?, ?, ?)}";

        try (Connection cn = ConfigBD.getConnection();
             CallableStatement cs = cn.prepareCall(sql)) {

            cs.setBytes(1, hexToBytes(commande.getIdClient()));
            cs.setBytes(2, hexToBytes(commande.getIdProduit()));
            cs.setInt(3, commande.getQuantite());
            cs.setBigDecimal(4, commande.getPrixVente());
            cs.setString(5, commande.getCommentaires());

            cs.execute();

        } catch (SQLException e) {
            throw new RuntimeException("Erreur lors de l'ajout de la commande", e);
        }
    }

    // Modifie une commande avec la procédure Oracle
    public void update(Commande commande) {

        String sql = "{call COMMANDES_UPDATE(?, ?, ?, ?, ?, ?)}";

        try (Connection cn = ConfigBD.getConnection();
             CallableStatement cs = cn.prepareCall(sql)) {

            cs.setBytes(1, hexToBytes(commande.getIdCommande()));
            cs.setBytes(2, hexToBytes(commande.getIdClient()));
            cs.setBytes(3, hexToBytes(commande.getIdProduit()));
            cs.setInt(4, commande.getQuantite());
            cs.setBigDecimal(5, commande.getPrixVente());
            cs.setString(6, commande.getCommentaires());

            cs.execute();

        } catch (SQLException e) {
            throw new RuntimeException("Erreur lors de la modification de la commande", e);
        }
    }

    // Supprime une commande avec la procédure Oracle
    public void delete(String idCommande) {

        String sql = "{call COMMANDES_DELETE(?)}";

        try (Connection cn = ConfigBD.getConnection();
             CallableStatement cs = cn.prepareCall(sql)) {

            cs.setBytes(1, hexToBytes(idCommande));

            cs.execute();

        } catch (SQLException e) {
            throw new RuntimeException("Erreur lors de la suppression de la commande", e);
        }
    }

    // Recherche les commandes d'un client à une date donnée
    public List<Commande> recherche(String idClient, Timestamp date) {

        List<Commande> commandes = new ArrayList<>();

        String sql = "{call COMMANDES_RECHERCHE(?, ?, ?)}";

        try (Connection cn = ConfigBD.getConnection();
             CallableStatement cs = cn.prepareCall(sql)) {

            cs.setBytes(1, hexToBytes(idClient));
            cs.setTimestamp(2, date);
            cs.registerOutParameter(3, OracleTypes.CURSOR);

            cs.execute();

            try (ResultSet rs = (ResultSet) cs.getObject(3)) {

                while (rs.next()) {

                    Commande commande = new Commande();

                    commande.setIdCommande(bytesToHex(rs.getBytes("ID_COMMANDE")));
                    commande.setIdClient(bytesToHex(rs.getBytes("ID_CLIENT")));
                    commande.setIdProduit(bytesToHex(rs.getBytes("ID_PRODUIT")));
                    commande.setQuantite(rs.getInt("QUANTITE"));
                    commande.setPrixVente(rs.getBigDecimal("PRIX_VENTE_COMMANDE"));
                    commande.setPrenom(rs.getString("PRENOM"));
                    commande.setNom(rs.getString("NOM"));
                    commande.setVille(rs.getString("VILLE"));

                    commande.setCodeProduit(rs.getString("CODE_PRODUIT"));
                    commande.setDescription(rs.getString("DESCRIPTION"));
                    commande.setPrixVenteProduit(rs.getBigDecimal("PRIX_VENTE_PRODUIT"));
                    commande.setMontantFacture(rs.getBigDecimal("MONTANT_FACTURE"));
                    commande.setSousTotal(rs.getBigDecimal("SOUS_TOTAL"));
                    commande.setMontantTaxes(rs.getBigDecimal("MONTANT_TAXES"));
                    commande.setTotal(rs.getBigDecimal("TOTAL"));
                    commande.setDateCreation(rs.getTimestamp("DATE_CREATION"));
                    commande.setDateModification(rs.getTimestamp("DATE_MODIFICATION"));

                    commandes.add(commande);
                }
            }

        } catch (SQLException e) {
            throw new RuntimeException("Erreur lors de la recherche des commandes", e);
        }

        return commandes;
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
