package com.mycompany.site.avec.bd.projet_final.model;

import java.math.BigDecimal;
import java.sql.Timestamp;

/**
 *
 * @author hp
 */
public class Produit {

    // Attributs représentant les colonnes de la table PRODUITS
    private String idProduit;
    private String codeProduit;
    private String description;
    private BigDecimal prixVente;
    private BigDecimal prixCoutant;
    private BigDecimal bufferOracle;
    private Timestamp utcDrift;
    private Timestamp dateCreation;
    private Timestamp dateModification;

    // Constructeur vide
    public Produit() {
    }

    // Constructeur avec le code du produit
    public Produit(String codeProduit) {
        this.codeProduit = codeProduit;
    }

    // Constructeur permettant d'initialiser tous les attributs
    public Produit(String idProduit, String codeProduit, String description,
            BigDecimal prixVente, BigDecimal prixCoutant,
            BigDecimal bufferOracle, Timestamp utcDrift,
            Timestamp dateCreation, Timestamp dateModification) {

        this.idProduit = idProduit;
        this.codeProduit = codeProduit;
        this.description = description;
        this.prixVente = prixVente;
        this.prixCoutant = prixCoutant;
        this.bufferOracle = bufferOracle;
        this.utcDrift = utcDrift;
        this.dateCreation = dateCreation;
        this.dateModification = dateModification;
    }

    // Getters et setters : permettent de lire et modifier les attributs

    public String getIdProduit() {
        return idProduit;
    }

    public void setIdProduit(String idProduit) {
        this.idProduit = idProduit;
    }

    public String getCodeProduit() {
        return codeProduit;
    }

    public void setCodeProduit(String codeProduit) {
        this.codeProduit = codeProduit;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public BigDecimal getPrixVente() {
        return prixVente;
    }

    public void setPrixVente(BigDecimal prixVente) {
        this.prixVente = prixVente;
    }

    public BigDecimal getPrixCoutant() {
        return prixCoutant;
    }

    public void setPrixCoutant(BigDecimal prixCoutant) {
        this.prixCoutant = prixCoutant;
    }

    public BigDecimal getBufferOracle() {
        return bufferOracle;
    }

    public void setBufferOracle(BigDecimal bufferOracle) {
        this.bufferOracle = bufferOracle;
    }

    public Timestamp getUtcDrift() {
        return utcDrift;
    }

    public void setUtcDrift(Timestamp utcDrift) {
        this.utcDrift = utcDrift;
    }

    public Timestamp getDateCreation() {
        return dateCreation;
    }

    public void setDateCreation(Timestamp dateCreation) {
        this.dateCreation = dateCreation;
    }

    public Timestamp getDateModification() {
        return dateModification;
    }

    public void setDateModification(Timestamp dateModification) {
        this.dateModification = dateModification;
    }
}