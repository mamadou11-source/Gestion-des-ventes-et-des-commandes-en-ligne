package com.mycompany.site.avec.bd.projet_final.model;

import java.math.BigDecimal;
import java.sql.Timestamp;

public class Commande {

    // Attributs représentant les colonnes de la commande
    private String idCommande;
    private String idClient;
    private String idProduit;
    private Integer quantite;
    private BigDecimal prixVente;
    private String commentaires;
    private BigDecimal sousTotal;
    private BigDecimal montantTaxes;
    private BigDecimal total;
    private Timestamp dateCreation;
    private Timestamp dateModification;

    // Informations du client
    private String prenom;
    private String nom;
    private String ville;

    // Informations du produit
    private String codeProduit;
    private String description;
    private BigDecimal prixVenteProduit;

    // Montant de la facture
    private BigDecimal montantFacture;

    public Commande() {
    }

    public Commande(String idClient, String idProduit) {
        this.idClient = idClient;
        this.idProduit = idProduit;
    }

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
        this.dateCreation = dateCreation;
        this.dateModification = dateModification;
    }

    public String getIdCommande() { return idCommande; }
    public void setIdCommande(String idCommande) { this.idCommande = idCommande; }

    public String getIdClient() { return idClient; }
    public void setIdClient(String idClient) { this.idClient = idClient; }

    public String getIdProduit() { return idProduit; }
    public void setIdProduit(String idProduit) { this.idProduit = idProduit; }

    public Integer getQuantite() { return quantite; }
    public void setQuantite(Integer quantite) { this.quantite = quantite; }

    public BigDecimal getPrixVente() { return prixVente; }
    public void setPrixVente(BigDecimal prixVente) { this.prixVente = prixVente; }

    public String getCommentaires() { return commentaires; }
    public void setCommentaires(String commentaires) { this.commentaires = commentaires; }

    public BigDecimal getSousTotal() { return sousTotal; }
    public void setSousTotal(BigDecimal sousTotal) { this.sousTotal = sousTotal; }

    public BigDecimal getMontantTaxes() { return montantTaxes; }
    public void setMontantTaxes(BigDecimal montantTaxes) { this.montantTaxes = montantTaxes; }

    public BigDecimal getTotal() { return total; }
    public void setTotal(BigDecimal total) { this.total = total; }

    public Timestamp getDateCreation() { return dateCreation; }
    public void setDateCreation(Timestamp dateCreation) { this.dateCreation = dateCreation; }

    public Timestamp getDateModification() { return dateModification; }
    public void setDateModification(Timestamp dateModification) { this.dateModification = dateModification; }

    public String getPrenom() { return prenom; }
    public void setPrenom(String prenom) { this.prenom = prenom; }

    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }

    public String getVille() { return ville; }
    public void setVille(String ville) { this.ville = ville; }

    public String getCodeProduit() { return codeProduit; }
    public void setCodeProduit(String codeProduit) { this.codeProduit = codeProduit; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public BigDecimal getPrixVenteProduit() { return prixVenteProduit; }
    public void setPrixVenteProduit(BigDecimal prixVenteProduit) {
        this.prixVenteProduit = prixVenteProduit;
    }

    public BigDecimal getMontantFacture() { return montantFacture; }
    public void setMontantFacture(BigDecimal montantFacture) {
        this.montantFacture = montantFacture;
    }
}