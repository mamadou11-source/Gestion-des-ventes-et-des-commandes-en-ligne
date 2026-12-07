package com.mycompany.site.avec.bd.projet_final.model;

import java.security.MessageDigest;
import java.security.SecureRandom;
import java.security.spec.KeySpec;
import java.util.Base64;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;

public class PasswordUtil {

    private static final int ITERATIONS = 310000;
    private static final int KEY_LENGTH = 256;
    private static final int SALT_LENGTH = 16;

    private static final SecureRandom RANDOM = new SecureRandom();

    // Génère un mot de passe chiffré
    public static String hash(String motDePasse) {

        try {
            byte[] salt = new byte[SALT_LENGTH];
            RANDOM.nextBytes(salt);

            KeySpec spec = new PBEKeySpec(
                    motDePasse.toCharArray(),
                    salt,
                    ITERATIONS,
                    KEY_LENGTH
            );

            SecretKeyFactory factory =
                    SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256");

            byte[] hash = factory.generateSecret(spec).getEncoded();

            return "PBKDF2$" + ITERATIONS + "$"
                    + Base64.getEncoder().encodeToString(salt) + "$"
                    + Base64.getEncoder().encodeToString(hash);

        } catch (Exception e) {
            throw new RuntimeException(
                    "Erreur lors de la sécurisation du mot de passe.", e
            );
        }
    }

    // Vérifie si le mot de passe saisi correspond au mot de passe enregistré
    public static boolean verify(String motDePasse, String motDePasseEnregistre) {

        if (motDePasse == null || motDePasseEnregistre == null) {
            return false;
        }

        try {
            String[] parties = motDePasseEnregistre.split("\\$");

            if (parties.length != 4 || !parties[0].equals("PBKDF2")) {
                return false;
            }

            int iterations = Integer.parseInt(parties[1]);

            byte[] salt = Base64.getDecoder().decode(parties[2]);
            byte[] hashEnregistre = Base64.getDecoder().decode(parties[3]);

            KeySpec spec = new PBEKeySpec(
                    motDePasse.toCharArray(),
                    salt,
                    iterations,
                    hashEnregistre.length * 8
            );

            SecretKeyFactory factory =
                    SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256");

            byte[] hashCalcule = factory.generateSecret(spec).getEncoded();

            return MessageDigest.isEqual(hashEnregistre, hashCalcule);

        } catch (Exception e) {
            return false;
        }
    }

    private PasswordUtil() {
    }
}
