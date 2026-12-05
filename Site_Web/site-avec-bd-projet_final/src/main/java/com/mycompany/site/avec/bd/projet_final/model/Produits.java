package com.mycompany.site.avec.bd.projet_final.model;

import java.sql.Connection;
import java.sql.CallableStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.math.BigDecimal;
import oracle.jdbc.OracleTypes;

// Gère les opérations sur la table PRODUITS
public class Produits {

    // Récupère tous les produits avec la fonction Oracle
    public List<Produit> selectAll() {

        List<Produit> produits = new ArrayList<>();

        String sql = "{? = call PRODUITS_SELECT_ALL()}";

        try (Connection cn = ConfigBD.getConnection();
             CallableStatement cs = cn.prepareCall(sql)) {

            cs.registerOutParameter(1, OracleTypes.CURSOR);
            cs.execute();

            try (ResultSet rs = (ResultSet) cs.getObject(1)) {

                while (rs.next()) {

                    Produit produit = new Produit();

                    produit.setIdProduit(bytesToHex(rs.getBytes("ID_PRODUIT")));
                    produit.setCodeProduit(rs.getString("CODE_PRODUIT"));
                    produit.setDescription(rs.getString("DESCRIPTION"));
                    produit.setPrixVente(rs.getBigDecimal("PRIX_VENTE"));
                    produit.setPrixCoutant(rs.getBigDecimal("PRIX_COUTANT"));
                    produit.setBufferOracle(rs.getBigDecimal("BUFFER_ORACLE"));
                    produit.setUtcDrift(rs.getTimestamp("UTC_DRIFT"));
                    produit.setDateCreation(rs.getTimestamp("DATE_CREATION"));
                    produit.setDateModification(rs.getTimestamp("DATE_MODIFICATION"));

                    produits.add(produit);
                }
            }

        } catch (SQLException e) {
            throw new RuntimeException("Erreur lors de la récupération des produits", e);
        }

        return produits;
    }

    // Récupère un produit à partir de son identifiant
    public Produit selectOne(String idProduit) {

        String sql = "{? = call PRODUITS_SELECT_ONE(?)}";

        try (Connection cn = ConfigBD.getConnection();
             CallableStatement cs = cn.prepareCall(sql)) {

            cs.registerOutParameter(1, OracleTypes.CURSOR);
            cs.setBytes(2, hexToBytes(idProduit));

            cs.execute();

            try (ResultSet rs = (ResultSet) cs.getObject(1)) {

                if (rs.next()) {

                    Produit produit = new Produit();

                    produit.setIdProduit(bytesToHex(rs.getBytes("ID_PRODUIT")));
                    produit.setCodeProduit(rs.getString("CODE_PRODUIT"));
                    produit.setDescription(rs.getString("DESCRIPTION"));
                    produit.setPrixVente(rs.getBigDecimal("PRIX_VENTE"));
                    produit.setPrixCoutant(rs.getBigDecimal("PRIX_COUTANT"));
                    produit.setBufferOracle(rs.getBigDecimal("BUFFER_ORACLE"));
                    produit.setUtcDrift(rs.getTimestamp("UTC_DRIFT"));
                    produit.setDateCreation(rs.getTimestamp("DATE_CREATION"));
                    produit.setDateModification(rs.getTimestamp("DATE_MODIFICATION"));

                    return produit;
                }
            }

        } catch (SQLException e) {
            throw new RuntimeException("Erreur lors de la récupération du produit", e);
        }

        return null;
    }

    // Ajoute un nouveau produit avec la procédure Oracle
    public void insert(Produit produit) {

        String sql = "{call PRODUITS_INSERT(?, ?, ?, ?, ?)}";

        try (Connection cn = ConfigBD.getConnection();
             CallableStatement cs = cn.prepareCall(sql)) {

            cs.setString(1, produit.getCodeProduit());
            cs.setString(2, produit.getDescription());
            cs.setBigDecimal(3, produit.getPrixVente());
            cs.setBigDecimal(4, produit.getPrixCoutant());
            cs.setBigDecimal(5, produit.getBufferOracle());

            cs.execute();

        } catch (SQLException e) {
            throw new RuntimeException("Erreur lors de l'ajout du produit", e);
        }
    }

    // Modifie un produit avec la procédure Oracle
    public void update(Produit produit) {

        String sql = "{call PRODUITS_UPDATE(?, ?, ?, ?, ?, ?)}";

        try (Connection cn = ConfigBD.getConnection();
             CallableStatement cs = cn.prepareCall(sql)) {

            cs.setBytes(1, hexToBytes(produit.getIdProduit()));
            cs.setString(2, produit.getCodeProduit());
            cs.setString(3, produit.getDescription());
            cs.setBigDecimal(4, produit.getPrixVente());
            cs.setBigDecimal(5, produit.getPrixCoutant());
            cs.setBigDecimal(6, produit.getBufferOracle());

            cs.execute();

        } catch (SQLException e) {
            throw new RuntimeException("Erreur lors de la modification du produit", e);
        }
    }

    // Supprime un produit avec la procédure Oracle
    public void delete(String idProduit) {

        String sql = "{call PRODUITS_DELETE(?)}";

        try (Connection cn = ConfigBD.getConnection();
             CallableStatement cs = cn.prepareCall(sql)) {

            cs.setBytes(1, hexToBytes(idProduit));

            cs.execute();

        } catch (SQLException e) {
            throw new RuntimeException("Erreur lors de la suppression du produit", e);
        }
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
