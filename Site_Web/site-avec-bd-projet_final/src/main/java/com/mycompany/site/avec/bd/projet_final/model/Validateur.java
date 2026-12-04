package com.mycompany.site.avec.bd.projet_final.model;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import java.util.Set;

public class Validateur {

    // Création du validateur
    private static final Validator v
            = Validation.buildDefaultValidatorFactory().getValidator();

    // Vérifie les contraintes d'un objet
    public static <T> Set<ConstraintViolation<T>> valider(T obj) {
        return v.validate(obj);
    }

    // Constructeur privé
    private Validateur() {
    }
}