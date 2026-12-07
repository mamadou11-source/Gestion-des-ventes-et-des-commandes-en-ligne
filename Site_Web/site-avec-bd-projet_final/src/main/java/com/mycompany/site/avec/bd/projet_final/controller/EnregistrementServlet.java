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
import jakarta.servlet.http.Part;

import jakarta.validation.ConstraintViolation;


/**
 *
 * @author hp
 */

@MultipartConfig(
        maxFileSize = 16 * 1024 * 1024,
        maxRequestSize = 17 * 1024 * 1024
)
@WebServlet(name = "EnregistrementServlet", urlPatterns = {"/EnregistrementServlet"})
public class EnregistrementServlet extends HttpServlet {

    private final Clients clients = new Clients();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.getRequestDispatcher("/WEB-INF/views/enregistrement.jsp")
                .forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        Client client = new Client();

        // Récupération des informations du formulaire
        client.setPrenom(request.getParameter("prenom"));
        client.setNom(request.getParameter("nom"));
        client.setAdresse(request.getParameter("adresse"));
        client.setVille(request.getParameter("ville"));
        client.setProvince(request.getParameter("province"));
        client.setCodePostal(request.getParameter("codePostal"));
        client.setUtilisateur(request.getParameter("utilisateur"));
        client.setMotDePasse(request.getParameter("motDePasse"));

        // Récupération de l'image
        Part fichierPhoto = request.getPart("photo");

        if (fichierPhoto != null && fichierPhoto.getSize() > 0) {
            try (InputStream input = fichierPhoto.getInputStream()) {
                client.setPhoto(input.readAllBytes());
            }
        }

        // Validation du formulaire
        Set<ConstraintViolation<Client>> violations =
                Validateur.valider(client);

        Map<String, String> erreurs = new HashMap<>();

        for (ConstraintViolation<Client> v : violations) {
            erreurs.putIfAbsent(
                    v.getPropertyPath().toString(),
                    v.getMessage()
            );
        }

        // Si des erreurs existent, retourner au formulaire
        if (!erreurs.isEmpty()) {
            request.setAttribute("erreurs", erreurs);
            request.setAttribute("client", client);

            request.getRequestDispatcher("/WEB-INF/views/enregistrement.jsp")
                    .forward(request, response);
            return;
        }

        try {

            // Sécurisation du mot de passe
            client.setMotDePasse(
                    PasswordUtil.hash(client.getMotDePasse())
            );

            // Insertion du client dans Oracle
            clients.insert(client);

            request.setAttribute(
                    "message",
                    "Votre inscription a été effectuée avec succès."
            );

        } catch (RuntimeException e) {

            getServletContext().log(
                    "Erreur lors de l'inscription du client.", e
            );

            erreurs.put(
                    "utilisateur",
                    "Impossible de créer le compte. Vérifiez les informations saisies."
            );

            request.setAttribute("erreurs", erreurs);
            request.setAttribute("client", client);
        }

        request.getRequestDispatcher("/WEB-INF/views/enregistrement.jsp")
                .forward(request, response);
    }
}