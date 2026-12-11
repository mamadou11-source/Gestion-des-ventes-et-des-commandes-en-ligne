package com.mycompany.site.avec.bd.projet_final.controller;

import com.mycompany.site.avec.bd.projet_final.model.Client;
import com.mycompany.site.avec.bd.projet_final.model.Clients;
import jakarta.servlet.ServletException;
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
// DEVELOPPEUR                DATE         MESSAGE
// Mamadou Lamine Thiam (2521974)   2026-12-10   Renforcement de la sécurité de la connexion.

public class ConnexionServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        String utilisateur = request.getParameter("utilisateur_POST_DATA");
        String motDePasse = request.getParameter("motDePasse_POST_DATA");

        if (utilisateur == null || utilisateur.isBlank()
                || motDePasse == null || motDePasse.isEmpty()) {

            request.setAttribute(
                    "erreur",
                    "Veuillez saisir votre nom d'utilisateur et votre mot de passe."
            );

            request.getRequestDispatcher("/WEB-INF/views/index.jsp")
                    .forward(request, response);

            return;
        }

        Clients clients = new Clients();

        Client client = clients.connexion(utilisateur, motDePasse);

        if (client != null) {

            HttpSession session = request.getSession();

            // Changement de l'identifiant de session après authentification
            request.changeSessionId();

            session.setAttribute("idClient", client.getIdClient());
            session.setAttribute("client", client);

            response.sendRedirect(request.getContextPath() + "/indexServlet");

        } else {

            request.setAttribute(
                    "erreur",
                    "Utilisateur ou mot de passe invalide."
            );

            request.getRequestDispatcher("/WEB-INF/views/index.jsp")
                    .forward(request, response);
        }
    }
}