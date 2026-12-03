/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package com.mycompany.site.avec.bd.projet_final.controller;

import com.mycompany.site.avec.bd.projet_final.model.Client;
import com.mycompany.site.avec.bd.projet_final.model.Validateur;
import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.ConstraintViolation;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/**
 *
 * @author hp
 */
@WebServlet(name = "EnregistrementServlet", urlPatterns = {"/EnregistrementServlet"})
public class EnregistrementServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
    //appeler la vue
    request.getRequestDispatcher("/WEB-INF/views/enregistrement.jsp")
            .forward(request,response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
      //creer obj client avec les valeurs du form
      Client client = new Client(request.getParameter("prenom")
      //,autre champs......
      );
      Set<ConstraintViolation<Client>> violations = Validateur.validate(client);
      //Map champ =message (1er message par champs si plusieurs)
      Map<String,String> erreurs= new HashMap<>();
      for(ConstraintViolation<Client> v: violations){
          erreurs.putIfAbsent(v.getPropertyPath().toString(),v.getMessage());
      }
      request.setAttribute("erreurs", erreurs);
      request.setAttribute("client", client);
      request.getRequestDispatcher("/WEB-INF/views/enregistrement.jsp")
              .forward(request, response);
      
    }
}
