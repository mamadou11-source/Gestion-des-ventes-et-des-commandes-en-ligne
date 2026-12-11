package com.mycompany.site.avec.bd.projet_final.controller;

import com.mycompany.site.avec.bd.projet_final.model.Client;
import com.mycompany.site.avec.bd.projet_final.model.Clients;
import com.mycompany.site.avec.bd.projet_final.model.PasswordUtil;
import com.mycompany.site.avec.bd.projet_final.model.Validateur;

import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import jakarta.servlet.http.Part;

import jakarta.validation.ConstraintViolation;

/**
 *
 * @author hp
 */

// Historique de révision
// DEVELOPPEUR/EUSE                 DATE         MESSAGE
// Mamadou Lamine Thiam (2521974)   2026-12-10   Création du servlet de modification du compte.
// Mamadou Lamine Thiam (2521974)   2026-12-10   Ajout du message pour les visiteurs non connectés.

@WebServlet(name = "CompteServlet", urlPatterns = {"/CompteServlet"})
@MultipartConfig(
        maxFileSize = 16 * 1024 * 1024,
        maxRequestSize = 17 * 1024 * 1024
)
public class CompteServlet extends HttpServlet {

    private final Clients clients = new Clients();

    // Affiche les informations du client connecté
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("idClient") == null) {

            request.setAttribute(
                    "erreur",
                    "Vous devez d'abord vous connecter pour accéder à cette page."
            );

            request.getRequestDispatcher("/WEB-INF/views/index.jsp")
                    .forward(request, response);

            return;
        }

        String idClient = (String) session.getAttribute("idClient");

        Client client = clients.selectOne(idClient);

        if (client == null) {

            session.invalidate();

            request.setAttribute(
                    "erreur",
                    "Votre session n'est plus valide. Veuillez vous connecter."
            );

            request.getRequestDispatcher("/WEB-INF/views/index.jsp")
                    .forward(request, response);

            return;
        }

        session.setAttribute("client", client);

        request.setAttribute("client", client);

        if ("1".equals(request.getParameter("success"))) {
            request.setAttribute(
                    "message",
                    "Votre compte a été modifié avec succès."
            );
        }

        request.getRequestDispatcher("/WEB-INF/views/compte.jsp")
                .forward(request, response);
    }

    // Traite la modification des informations du client
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("idClient") == null) {

            request.setAttribute(
                    "erreur",
                    "Vous devez d'abord vous connecter pour accéder à cette page."
            );

            request.getRequestDispatcher("/WEB-INF/views/index.jsp")
                    .forward(request, response);

            return;
        }

        String idClient = (String) session.getAttribute("idClient");

        // Récupération du client existant dans Oracle
        Client client = clients.selectOne(idClient);

        if (client == null) {

            session.invalidate();

            request.setAttribute(
                    "erreur",
                    "Votre session n'est plus valide. Veuillez vous connecter."
            );

            request.getRequestDispatcher("/WEB-INF/views/index.jsp")
                    .forward(request, response);

            return;
        }

        // Récupération des informations du formulaire
        client.setPrenom(request.getParameter("prenom"));
        client.setNom(request.getParameter("nom"));
        client.setAdresse(request.getParameter("adresse"));
        client.setVille(request.getParameter("ville"));
        client.setProvince(request.getParameter("province"));
        client.setCodePostal(request.getParameter("codePostal"));
        client.setUtilisateur(request.getParameter("utilisateur"));
        client.setMotDePasse(request.getParameter("motDePasse"));

        // Récupération de la nouvelle photo
        Part fichierPhoto = request.getPart("photo");

        if (fichierPhoto != null && fichierPhoto.getSize() > 0) {

            try (InputStream input = fichierPhoto.getInputStream()) {
                client.setPhoto(input.readAllBytes());
            }
        }

        // Validation des informations
        Set<ConstraintViolation<Client>> violations =
                Validateur.valider(client);

        Map<String, String> erreurs = new HashMap<>();

        for (ConstraintViolation<Client> v : violations) {
            erreurs.putIfAbsent(
                    v.getPropertyPath().toString(),
                    v.getMessage()
            );
        }

        // Retour au formulaire si des erreurs existent
        if (!erreurs.isEmpty()) {

            request.setAttribute("erreurs", erreurs);
            request.setAttribute("client", client);

            request.getRequestDispatcher("/WEB-INF/views/compte.jsp")
                    .forward(request, response);

            return;
        }

        try {

            // Chiffrement du nouveau mot de passe
            client.setMotDePasse(
                    PasswordUtil.hash(client.getMotDePasse())
            );

            // Modification du client dans Oracle
            clients.update(client);

            // Actualisation des informations dans la session
            session.setAttribute("client", client);

            // Redirection après modification
            response.sendRedirect(
                    request.getContextPath() + "/CompteServlet?success=1"
            );

        } catch (RuntimeException e) {

            getServletContext().log(
                    "Erreur lors de la modification du compte.", e
            );

            erreurs.put(
                    "utilisateur",
                    "Impossible de modifier le compte. Vérifiez les informations saisies."
            );

            request.setAttribute("erreurs", erreurs);
            request.setAttribute("client", client);

            request.getRequestDispatcher("/WEB-INF/views/compte.jsp")
                    .forward(request, response);
        }
    }
}