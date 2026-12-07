package com.mycompany.site.avec.bd.projet_final.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;
import java.sql.Timestamp;

/**
 *
 * @author hp
 */
public class Client {

    // Attributs représentant les colonnes de la table CLIENTS
    private String idClient;

    @NotBlank(message = "Le prénom est obligatoire.")
    @Size(max = 20, message = "Le prénom ne peut pas dépasser 20 caractères.")
    private String prenom;

    @NotBlank(message = "Le nom est obligatoire.")
    @Size(max = 20, message = "Le nom ne peut pas dépasser 20 caractères.")
    private String nom;

    @NotBlank(message = "L'adresse est obligatoire.")
    @Size(max = 25, message = "L'adresse ne peut pas dépasser 25 caractères.")
    private String adresse;

    @NotBlank(message = "La ville est obligatoire.")
    @Size(max = 25, message = "La ville ne peut pas dépasser 25 caractères.")
    private String ville;

    @Size(max = 25, message = "La province ne peut pas dépasser 25 caractères.")
    private String province;

    @NotBlank(message = "Le code postal est obligatoire.")
    @Size(max = 7, message = "Le code postal ne peut pas dépasser 7 caractères.")
    private String codePostal;

    @NotBlank(message = "Le nom d'utilisateur est obligatoire.")
    @Size(max = 15, message = "Le nom d'utilisateur ne peut pas dépasser 15 caractères.")
    private String utilisateur;

    @NotBlank(message = "Le mot de passe est obligatoire.")
    @Size(max = 255, message = "Le mot de passe ne peut pas dépasser 255 caractères.")
    private String motDePasse;

    @NotNull(message = "L'image est obligatoire.")
    @Size(max = 16 * 1024 * 1024, message = "L'image ne peut pas dépasser 16 Mo.")
    private byte[] photo;

    private String nationalite;
    private BigDecimal poids;
    private BigDecimal temperature;
    private Timestamp utcDrift;
    private Timestamp dateCreation;
    private Timestamp dateModification;

    // Constructeur vide
    public Client() {
    }

    // Constructeur avec le prénom
    public Client(String prenom) {
        this.prenom = prenom;
    }

    // Constructeur permettant d'initialiser tous les attributs
    public Client(String idClient, String prenom, String nom, String adresse,
            String ville, String province, String codePostal, String utilisateur,
            String motDePasse, byte[] photo, String nationalite,
            BigDecimal poids, BigDecimal temperature, Timestamp utcDrift,
            Timestamp dateCreation, Timestamp dateModification) {

        this.idClient = idClient;
        this.prenom = prenom;
        this.nom = nom;
        this.adresse = adresse;
        this.ville = ville;
        this.province = province;
        this.codePostal = codePostal;
        this.utilisateur = utilisateur;
        this.motDePasse = motDePasse;
        this.photo = photo;
        this.nationalite = nationalite;
        this.poids = poids;
        this.temperature = temperature;
        this.utcDrift = utcDrift;
        this.dateCreation = dateCreation;
        this.dateModification = dateModification;
    }

    // Getters et setters

    public String getIdClient() {
        return idClient;
    }

    public void setIdClient(String idClient) {
        this.idClient = idClient;
    }

    public String getPrenom() {
        return prenom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getAdresse() {
        return adresse;
    }

    public void setAdresse(String adresse) {
        this.adresse = adresse;
    }

    public String getVille() {
        return ville;
    }

    public void setVille(String ville) {
        this.ville = ville;
    }

    public String getProvince() {
        return province;
    }

    public void setProvince(String province) {
        this.province = province;
    }

    public String getCodePostal() {
        return codePostal;
    }

    public void setCodePostal(String codePostal) {
        this.codePostal = codePostal;
    }

    public String getUtilisateur() {
        return utilisateur;
    }

    public void setUtilisateur(String utilisateur) {
        this.utilisateur = utilisateur;
    }

    public String getMotDePasse() {
        return motDePasse;
    }

    public void setMotDePasse(String motDePasse) {
        this.motDePasse = motDePasse;
    }

    public byte[] getPhoto() {
        return photo;
    }

    public void setPhoto(byte[] photo) {
        this.photo = photo;
    }

    public String getNationalite() {
        return nationalite;
    }

    public void setNationalite(String nationalite) {
        this.nationalite = nationalite;
    }

    public BigDecimal getPoids() {
        return poids;
    }

    public void setPoids(BigDecimal poids) {
        this.poids = poids;
    }

    public BigDecimal getTemperature() {
        return temperature;
    }

    public void setTemperature(BigDecimal temperature) {
        this.temperature = temperature;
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