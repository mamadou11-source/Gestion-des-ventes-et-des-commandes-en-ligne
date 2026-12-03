/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.site.avec.bd.projet_final.model;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import java.util.Set;

/**
 *
 * @author hp
 */
public class Validateur {
    private static final Validator v =Validation.buildDefaultValidatorFactory().getValidator();

    public static Set<ConstraintViolation<Client>> validate(Client client) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    private Validateur(){
    }
    public static <T> Set<ConstraintViolation<T>> valider(T obj){
        return v.validate(obj);
    }
}
