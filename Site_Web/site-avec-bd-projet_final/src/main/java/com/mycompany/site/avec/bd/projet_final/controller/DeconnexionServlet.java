package com.mycompany.site.avec.bd.projet_final.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;

/**
 *
 * @author hp
 */

// Historique de révision
// DEVELOPPEUR            DATE         MESSAGE
// Mamadou Lamine Thiam (2521974)   2026-12-10   Vérification et sécurisation de la déconnexion.

@WebServlet(name = "DeconnexionServlet", urlPatterns = {"/DeconnexionServlet"})
public class DeconnexionServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session != null) {
            session.invalidate();
        }

        response.sendRedirect(request.getContextPath() + "/");
    }
}