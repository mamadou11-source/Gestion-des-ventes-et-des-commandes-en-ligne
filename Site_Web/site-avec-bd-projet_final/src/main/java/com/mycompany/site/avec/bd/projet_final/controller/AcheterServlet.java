package com.mycompany.site.avec.bd.projet_final.controller;

import com.mycompany.site.avec.bd.projet_final.model.Produit;
import com.mycompany.site.avec.bd.projet_final.model.Produits;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

/**
 *
 * @author hp
 */


public class AcheterServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        if (request.getSession().getAttribute("idClient") == null) {
            request.getRequestDispatcher("/WEB-INF/views/acheter.jsp")
                    .forward(request, response);
            return;
        }

        Produits produits = new Produits();
        List<Produit> listeProduits = produits.selectAll();

        request.setAttribute("listeProduits", listeProduits);

        request.getRequestDispatcher("/WEB-INF/views/acheter.jsp")
                .forward(request, response);
    }
}