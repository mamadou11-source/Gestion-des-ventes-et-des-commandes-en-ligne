package com.mycompany.site.avec.bd.projet_final.model;

import java.math.BigDecimal;
import java.sql.Timestamp;

/**
 *
 * @author hp
 */
public class Commande {

    // Attributs représentant les colonnes de la table COMMANDES
    private String idCommande;
    private String idClient;
    private String idProduit;
    private Integer quantite;
    private BigDecimal prixVente;
    private String commentaires;
    private BigDecimal sousTotal;
    private BigDecimal montantTaxes;
    private BigDecimal total;
    private Timestamp utcDrift;
    private Timestamp dateCreation;
    private Timestamp dateModification;

    // Constructeur vide
    public Commande() {
    }

    // Constructeur avec les identifiants du client et du produit
    public Commande(String idClient, String idProduit) {
        this.idClient = idClient;
        this.idProduit = idProduit;
    }

    // Constructeur permettant d'initialiser les attributs
    public Commande(String idCommande, String idClient, String idProduit,
            Integer quantite, BigDecimal prixVente, String commentaires,
            Timestamp utcDrift, Timestamp dateCreation,
            Timestamp dateModification) {

        this.idCommande = idCommande;
        this.idClient = idClient;
        this.idProduit = idProduit;
        this.quantite = quantite;
        this.prixVente = prixVente;
        this.commentaires = commentaires;
        this.utcDrift = utcDrift;
        this.dateCreation = dateCreation;
        this.dateModification = dateModification;
    }

    // Getters et setters : permettent de lire et modifier les attributs

    public String getIdCommande() {
        return idCommande;
    }

    public void setIdCommande(String idCommande) {
        this.idCommande = idCommande;
    }

    public String getIdClient() {
        return idClient;
    }

    public void setIdClient(String idClient) {
        this.idClient = idClient;
    }

    public String getIdProduit() {
        return idProduit;
    }

    public void setIdProduit(String idProduit) {
        this.idProduit = idProduit;
    }

    public Integer getQuantite() {
        return quantite;
    }

    public void setQuantite(Integer quantite) {
        this.quantite = quantite;
    }

    public BigDecimal getPrixVente() {
        return prixVente;
    }

    public void setPrixVente(BigDecimal prixVente) {
        this.prixVente = prixVente;
    }

    public String getCommentaires() {
        return commentaires;
    }

    public void setCommentaires(String commentaires) {
        this.commentaires = commentaires;
    }

    public BigDecimal getSousTotal() {
        return sousTotal;
    }

    public void setSousTotal(BigDecimal sousTotal) {
        this.sousTotal = sousTotal;
    }

    public BigDecimal getMontantTaxes() {
        return montantTaxes;
    }

    public void setMontantTaxes(BigDecimal montantTaxes) {
        this.montantTaxes = montantTaxes;
    }

    public BigDecimal getTotal() {
        return total;
    }

    public void setTotal(BigDecimal total) {
        this.total = total;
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