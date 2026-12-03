package com.mycompany.site.avec.bd.projet_final.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/**
 *
 * @author hp
 */
public class Client {
    //variable
    @NotBlank (message="Le prénom est obligatoire.")
    @Size(max= 20, message="Le prénom ne peut pas depasser 20 caractères.")
    private String prenom;
    
    //Constructeur
    public Client(String prenom){
    this.prenom= prenom;
    }
    //getters/setters
    public String getPrenom()
    {return prenom;}
    public void setPrenom(String prenom)
    {this.prenom=prenom;}
    
    //pour
    
}
