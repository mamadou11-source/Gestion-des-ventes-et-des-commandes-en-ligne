-- =====================================================
-- PROJET 420-PA3-AS
-- BASE DE DONNEES ORACLE
-- =====================================================
-- Developpeur : [MAMADOU LAMINE THIAM]
-- Numero etudiant : [2521974]
-- Date : 2026-12-11
-- Description : Creation de la table CLIENTS
-- =====================================================


-- =====================================================
-- 1. TEST DE GENERATION UUID
-- =====================================================

SELECT SYS_GUID()
FROM DUAL;

-- =====================================================
-- 2. VERIFICATION DE LA TABLE
-- =====================================================

DESC CLIENTS;


-- =====================================================
-- 3. VERIFICATION DES CONTRAINTES
-- =====================================================

SELECT
    CONSTRAINT_NAME,
    CONSTRAINT_TYPE,
    TABLE_NAME,
    STATUS
FROM USER_CONSTRAINTS
WHERE TABLE_NAME = 'CLIENTS';


-- =====================================================
-- 5. VERIFICATION DES COLONNES ET CONTRAINTES
-- =====================================================

SELECT
    CONSTRAINT_NAME,
    COLUMN_NAME,
    SEARCH_CONDITION
FROM USER_CONSTRAINTS
JOIN USER_CONS_COLUMNS
USING (CONSTRAINT_NAME, TABLE_NAME)
WHERE TABLE_NAME = 'CLIENTS'
ORDER BY CONSTRAINT_NAME;


-- =====================================================
-- 6. VERIFICATION DES INDEX
-- =====================================================

SELECT
    INDEX_NAME,
    TABLE_NAME,
    UNIQUENESS
FROM USER_INDEXES
WHERE TABLE_NAME = 'CLIENTS';

-- =====================================================
-- 7. VERIFICATION DE LA TABLE PRODUITS
-- =====================================================

DESC PRODUITS;


-- =====================================================
-- 8. VERIFICATION DES COLONNES ET CONTRAINTES PRODUITS
-- =====================================================

SELECT
    CONSTRAINT_NAME,
    COLUMN_NAME,
    SEARCH_CONDITION
FROM USER_CONSTRAINTS
JOIN USER_CONS_COLUMNS
USING (CONSTRAINT_NAME, TABLE_NAME)
WHERE TABLE_NAME = 'PRODUITS'
ORDER BY CONSTRAINT_NAME;


-- =====================================================
-- 9. VERIFICATION DES INDEX PRODUITS
-- =====================================================

SELECT
    INDEX_NAME,
    TABLE_NAME,
    UNIQUENESS
FROM USER_INDEXES
WHERE TABLE_NAME = 'PRODUITS';


-- =====================================================
-- 10. VERIFICATION DE LA TABLE COMMANDES
-- =====================================================

DESC COMMANDES;


-- =====================================================
-- 11. VERIFICATION DES CONTRAINTES COMMANDES
-- =====================================================

SELECT
    CONSTRAINT_NAME,
    CONSTRAINT_TYPE,
    TABLE_NAME,
    STATUS
FROM USER_CONSTRAINTS
WHERE TABLE_NAME = 'COMMANDES';


-- =====================================================
-- 12. VERIFICATION DES COLONNES ET CONTRAINTES COMMANDES
-- =====================================================

SELECT
    CONSTRAINT_NAME,
    COLUMN_NAME,
    SEARCH_CONDITION
FROM USER_CONSTRAINTS
JOIN USER_CONS_COLUMNS
USING (CONSTRAINT_NAME, TABLE_NAME)
WHERE TABLE_NAME = 'COMMANDES'
ORDER BY CONSTRAINT_NAME;


-- =====================================================
-- 13. VERIFICATION DES INDEX COMMANDES
-- =====================================================

SELECT
    INDEX_NAME,
    TABLE_NAME,
    UNIQUENESS
FROM USER_INDEXES
WHERE TABLE_NAME = 'COMMANDES';


-- =====================================================
-- 14. VERIFICATION DE LA VUE COMMANDES
-- =====================================================

DESC V_DTX_COMMANDES;


-- =====================================================
-- 15. AFFICHAGE DES DONNEES DE LA VUE
-- =====================================================

SELECT *
FROM V_DTX_COMMANDES;

-- J'ai créé mes deux index COMMANDE_INDEX_CLIENT et COMMANDE_INDEX_PRODUIT

--1- procedure afficher tous les clients
CREATE OR REPLACE PROCEDURE CLIENTS_SELECT_ALL (
    P_RESULTAT OUT SYS_REFCURSOR
)
AS
    -- Historique de révision
    -- DEVELOPEUR/EUSE                 DATE        MESSAGE
    -- Mamadou Lamine Thiam (2521974)  2026-12-03  Création de CLIENTS_SELECT_ALL.
BEGIN
    -- Retourner tous les clients triés par nom et prénom.
    OPEN P_RESULTAT FOR
        SELECT *
        FROM CLIENTS
        ORDER BY NOM, PRENOM;
END;
/

--2-Procedure Afficher un seul client
CREATE OR REPLACE PROCEDURE CLIENTS_SELECT_ONE (
    P_ID_CLIENT IN RAW,
    P_RESULTAT OUT SYS_REFCURSOR
)
AS
    -- Historique de révision
    -- DEVELOPEUR/EUSE                 DATE        MESSAGE
    -- Mamadou Lamine Thiam (2521974)  2026-12-03  Création de CLIENTS_SELECT_ONE.
BEGIN
    -- Retourner le client correspondant à son identifiant.
    OPEN P_RESULTAT FOR
        SELECT *
        FROM CLIENTS
        WHERE ID_CLIENT = P_ID_CLIENT;
END;
/

--3-Procedure clients_insert
CREATE OR REPLACE PROCEDURE CLIENTS_INSERT (
    P_PRENOM       IN CLIENTS.PRENOM%TYPE,
    P_NOM          IN CLIENTS.NOM%TYPE,
    P_ADRESSE      IN CLIENTS.ADRESSE%TYPE,
    P_VILLE        IN CLIENTS.VILLE%TYPE,
    P_PROVINCE     IN CLIENTS.PROVINCE%TYPE,
    P_CODE_POSTAL  IN CLIENTS.CODE_POSTAL%TYPE,
    P_UTILISATEUR  IN CLIENTS.UTILISATEUR%TYPE,
    P_MOT_DE_PASSE IN CLIENTS.MOT_DE_PASSE%TYPE,
    P_PHOTO        IN CLIENTS.PHOTO%TYPE
)
AS
    -- Historique de révision
    -- DEVELOPEUR/EUSE                 DATE        MESSAGE
    -- Mamadou Lamine Thiam (2521974)  2026-12-11  Adaptation après suppression des anciennes colonnes.
BEGIN
    INSERT INTO CLIENTS (
        PRENOM,
        NOM,
        ADRESSE,
        VILLE,
        PROVINCE,
        CODE_POSTAL,
        UTILISATEUR,
        MOT_DE_PASSE,
        PHOTO
    )
    VALUES (
        P_PRENOM,
        P_NOM,
        P_ADRESSE,
        P_VILLE,
        P_PROVINCE,
        P_CODE_POSTAL,
        P_UTILISATEUR,
        P_MOT_DE_PASSE,
        P_PHOTO
    );
END;
/

--4-procedure clients_update
CREATE OR REPLACE PROCEDURE CLIENTS_UPDATE (
    P_ID_CLIENT    IN CLIENTS.ID_CLIENT%TYPE,
    P_PRENOM       IN CLIENTS.PRENOM%TYPE,
    P_NOM          IN CLIENTS.NOM%TYPE,
    P_ADRESSE      IN CLIENTS.ADRESSE%TYPE,
    P_VILLE        IN CLIENTS.VILLE%TYPE,
    P_PROVINCE     IN CLIENTS.PROVINCE%TYPE,
    P_CODE_POSTAL  IN CLIENTS.CODE_POSTAL%TYPE,
    P_UTILISATEUR  IN CLIENTS.UTILISATEUR%TYPE,
    P_MOT_DE_PASSE IN CLIENTS.MOT_DE_PASSE%TYPE,
    P_PHOTO        IN CLIENTS.PHOTO%TYPE
)
AS
    -- Historique de révision
    -- DEVELOPEUR/EUSE                 DATE        MESSAGE
    -- Mamadou Lamine Thiam (2521974)  2026-12-11  Adaptation après suppression des anciennes colonnes.
BEGIN
    UPDATE CLIENTS
    SET
        PRENOM = P_PRENOM,
        NOM = P_NOM,
        ADRESSE = P_ADRESSE,
        VILLE = P_VILLE,
        PROVINCE = P_PROVINCE,
        CODE_POSTAL = P_CODE_POSTAL,
        UTILISATEUR = P_UTILISATEUR,
        MOT_DE_PASSE = P_MOT_DE_PASSE,
        PHOTO = P_PHOTO,
        DATE_MODIFICATION = SYSTIMESTAMP
    WHERE ID_CLIENT = P_ID_CLIENT;
END;
/
--5-procedure clients_delete
CREATE OR REPLACE PROCEDURE CLIENTS_DELETE (
    P_ID_CLIENT IN CLIENTS.ID_CLIENT%TYPE
)
AS
    -- Historique de révision
    -- DEVELOPEUR/EUSE                 DATE        MESSAGE
    -- Mamadou Lamine Thiam (2521974)  2026-12-03  Création de CLIENTS_DELETE.
BEGIN
    -- Supprimer le client correspondant à son identifiant.
    DELETE FROM CLIENTS
    WHERE ID_CLIENT = P_ID_CLIENT;
END;
/

--1-P.produit produits_select_all
CREATE OR REPLACE PROCEDURE PRODUITS_SELECT_ALL (
    P_RESULTAT OUT SYS_REFCURSOR
)
AS
    -- Historique de révision
    -- DEVELOPEUR/EUSE                 DATE        MESSAGE
    -- Mamadou Lamine Thiam (2521974)  2026-12-03  Création de PRODUITS_SELECT_ALL.
BEGIN
    -- Retourner tous les produits triés par code.
    OPEN P_RESULTAT FOR
        SELECT *
        FROM PRODUITS
        ORDER BY CODE_PRODUIT;
END;
/

--2-P.produit produits_select_one
CREATE OR REPLACE PROCEDURE PRODUITS_SELECT_ONE (
    P_ID_PRODUIT IN PRODUITS.ID_PRODUIT%TYPE,
    P_RESULTAT OUT SYS_REFCURSOR
)
AS
    -- Historique de révision
    -- DEVELOPEUR/EUSE                 DATE        MESSAGE
    -- Mamadou Lamine Thiam (2521974)  2026-12-03  Création de PRODUITS_SELECT_ONE.
BEGIN
    -- Retourner le produit correspondant à son identifiant.
    OPEN P_RESULTAT FOR
        SELECT *
        FROM PRODUITS
        WHERE ID_PRODUIT = P_ID_PRODUIT;
END;
/
--3-P.produit produits_insert
CREATE OR REPLACE PROCEDURE PRODUITS_INSERT (
    P_CODE_PRODUIT  IN PRODUITS.CODE_PRODUIT%TYPE,
    P_DESCRIPTION   IN PRODUITS.DESCRIPTION%TYPE,
    P_PRIX_VENTE    IN PRODUITS.PRIX_VENTE%TYPE,
    P_PRIX_COUTANT  IN PRODUITS.PRIX_COUTANT%TYPE
)
AS
    -- Historique de révision
    -- DEVELOPEUR/EUSE                 DATE        MESSAGE
    -- Mamadou Lamine Thiam (2521974)  2026-12-11  Adaptation après suppression de BUFFER_ORACLE.
BEGIN
    -- Insérer les informations du nouveau produit.
    INSERT INTO PRODUITS (
        CODE_PRODUIT,
        DESCRIPTION,
        PRIX_VENTE,
        PRIX_COUTANT
    )
    VALUES (
        P_CODE_PRODUIT,
        P_DESCRIPTION,
        P_PRIX_VENTE,
        P_PRIX_COUTANT
    );
END;
/

--4-P.produit produits_update
CREATE OR REPLACE PROCEDURE PRODUITS_UPDATE (
    P_ID_PRODUIT   IN PRODUITS.ID_PRODUIT%TYPE,
    P_CODE_PRODUIT IN PRODUITS.CODE_PRODUIT%TYPE,
    P_DESCRIPTION  IN PRODUITS.DESCRIPTION%TYPE,
    P_PRIX_VENTE   IN PRODUITS.PRIX_VENTE%TYPE,
    P_PRIX_COUTANT IN PRODUITS.PRIX_COUTANT%TYPE
)
AS
    -- Historique de révision
    -- DEVELOPEUR/EUSE                 DATE        MESSAGE
    -- Mamadou Lamine Thiam (2521974)  2026-12-11  Adaptation après suppression de BUFFER_ORACLE.
BEGIN
    -- Modifier les informations du produit sélectionné.
    UPDATE PRODUITS
    SET
        CODE_PRODUIT = P_CODE_PRODUIT,
        DESCRIPTION = P_DESCRIPTION,
        PRIX_VENTE = P_PRIX_VENTE,
        PRIX_COUTANT = P_PRIX_COUTANT,
        DATE_MODIFICATION = SYSTIMESTAMP
    WHERE ID_PRODUIT = P_ID_PRODUIT;
END;
/

--5-P.produit produits_delete
CREATE OR REPLACE PROCEDURE PRODUITS_DELETE (
    P_ID_PRODUIT IN PRODUITS.ID_PRODUIT%TYPE
)
AS
    -- Historique de révision
    -- DEVELOPEUR/EUSE                 DATE        MESSAGE
    -- Mamadou Lamine Thiam (2521974)  2026-12-03  Création de PRODUITS_DELETE.
BEGIN
    -- Supprimer le produit correspondant à son identifiant.
    DELETE FROM PRODUITS
    WHERE ID_PRODUIT = P_ID_PRODUIT;
END;
/

--1-P.commande COMMANDES_SELECT_ALL
CREATE OR REPLACE PROCEDURE COMMANDES_SELECT_ALL (
    P_RESULTAT OUT SYS_REFCURSOR
)
AS
    -- Historique de révision
    -- DEVELOPEUR/EUSE                 DATE        MESSAGE
    -- Mamadou Lamine Thiam (2521974)  2026-12-03  Création de COMMANDES_SELECT_ALL.
BEGIN
    -- Retourner toutes les commandes de la plus récente à la plus ancienne.
    OPEN P_RESULTAT FOR
        SELECT *
        FROM COMMANDES
        ORDER BY DATE_CREATION DESC;
END;
/

--2-P.commande COMMANDES_SELECT_ONE
CREATE OR REPLACE PROCEDURE COMMANDES_SELECT_ONE (
    P_ID_COMMANDE IN COMMANDES.ID_COMMANDE%TYPE,
    P_RESULTAT OUT SYS_REFCURSOR
)
AS
    -- Historique de révision
    -- DEVELOPEUR/EUSE                 DATE        MESSAGE
    -- Mamadou Lamine Thiam (2521974)  2026-12-03  Création de COMMANDES_SELECT_ONE.
BEGIN
    -- Retourner la commande correspondant à son identifiant.
    OPEN P_RESULTAT FOR
        SELECT *
        FROM COMMANDES
        WHERE ID_COMMANDE = P_ID_COMMANDE;
END;
/

--3-P.commande
CREATE OR REPLACE PROCEDURE COMMANDES_INSERT (
    P_ID_CLIENT    IN COMMANDES.ID_CLIENT%TYPE,
    P_ID_PRODUIT   IN COMMANDES.ID_PRODUIT%TYPE,
    P_QUANTITE     IN COMMANDES.QUANTITE%TYPE,
    P_PRIX_VENTE   IN COMMANDES.PRIX_VENTE%TYPE,
    P_COMMENTAIRES IN COMMANDES.COMMENTAIRES%TYPE
)
AS
    -- Historique de révision
    -- DEVELOPEUR/EUSE                 DATE        MESSAGE
    -- Mamadou Lamine Thiam (2521974)  2026-12-11  Adaptation après suppression de ECOFRAIS.
BEGIN
    -- Insérer les informations de la nouvelle commande.
    INSERT INTO COMMANDES (
        ID_CLIENT,
        ID_PRODUIT,
        QUANTITE,
        PRIX_VENTE,
        COMMENTAIRES
    )
    VALUES (
        P_ID_CLIENT,
        P_ID_PRODUIT,
        P_QUANTITE,
        P_PRIX_VENTE,
        P_COMMENTAIRES
    );
END;
/

--4-P.commande COMMANDES_INSERT
CREATE OR REPLACE PROCEDURE COMMANDES_UPDATE (
    P_ID_COMMANDE  IN COMMANDES.ID_COMMANDE%TYPE,
    P_ID_CLIENT    IN COMMANDES.ID_CLIENT%TYPE,
    P_ID_PRODUIT   IN COMMANDES.ID_PRODUIT%TYPE,
    P_QUANTITE     IN COMMANDES.QUANTITE%TYPE,
    P_PRIX_VENTE   IN COMMANDES.PRIX_VENTE%TYPE,
    P_COMMENTAIRES IN COMMANDES.COMMENTAIRES%TYPE
)
AS
    -- Historique de révision
    -- DEVELOPEUR/EUSE                 DATE        MESSAGE
    -- Mamadou Lamine Thiam (2521974)  2026-12-11  Adaptation après suppression de ECOFRAIS.
BEGIN
    -- Modifier les informations de la commande sélectionnée.
    UPDATE COMMANDES
    SET
        ID_CLIENT = P_ID_CLIENT,
        ID_PRODUIT = P_ID_PRODUIT,
        QUANTITE = P_QUANTITE,
        PRIX_VENTE = P_PRIX_VENTE,
        COMMENTAIRES = P_COMMENTAIRES,
        DATE_MODIFICATION = SYSTIMESTAMP
    WHERE ID_COMMANDE = P_ID_COMMANDE;
END;
/

--5-P.commande COMMANDES_DELETE
CREATE OR REPLACE PROCEDURE COMMANDES_DELETE (
    P_ID_COMMANDE IN COMMANDES.ID_COMMANDE%TYPE
)
AS
    -- Historique de révision
    -- DEVELOPEUR/EUSE                 DATE        MESSAGE
    -- Mamadou Lamine Thiam (2521974)  2026-12-03  Création de COMMANDES_DELETE.
BEGIN
    -- Supprimer la commande correspondant à son identifiant.
    DELETE FROM COMMANDES
    WHERE ID_COMMANDE = P_ID_COMMANDE;
END;
/

--1- Procedure CLIENTS_LOGIN
CREATE OR REPLACE PROCEDURE CLIENTS_LOGIN (
    P_UTILISATEUR IN CLIENTS.UTILISATEUR%TYPE,
    P_RESULTAT OUT SYS_REFCURSOR
)
AS
    -- Historique de révision
    -- DEVELOPEUR/EUSE                 DATE        MESSAGE
    -- Mamadou Lamine Thiam (2521974)  2026-12-03  Création de CLIENTS_LOGIN.
BEGIN
    -- Retourner le mot de passe associé au nom d'utilisateur.
    -- Remplacer encryption par securityCryptedOn.
    OPEN P_RESULTAT FOR
        SELECT
            CASE
                WHEN MOT_DE_PASSE = 'encryption'
                THEN 'securityCryptedOn'
                ELSE MOT_DE_PASSE
            END AS MOT_DE_PASSE
        FROM CLIENTS
        WHERE UTILISATEUR = P_UTILISATEUR;
END;
/

--2- Procedure COMMANDES_RECHERCHE
CREATE OR REPLACE PROCEDURE COMMANDES_RECHERCHE (
    P_ID_CLIENT IN CLIENTS.ID_CLIENT%TYPE,
    P_DATE IN COMMANDES.DATE_CREATION%TYPE,
    P_RESULTAT OUT SYS_REFCURSOR
)
AS
    -- Historique de révision
    -- DEVELOPEUR/EUSE                 DATE        MESSAGE
    -- Mamadou Lamine Thiam (2521974)  2026-12-03  Création de COMMANDES_RECHERCHE.
BEGIN
    -- Rechercher les commandes du client à partir de la date fournie.
    -- Si la date est NULL, retourner toutes ses commandes.
    OPEN P_RESULTAT FOR
        SELECT
            V.*,
            (V.PRIX_VENTE_COMMANDE * V.QUANTITE * 3.14159)
                AS MONTANT_FACTURE
        FROM V_DTX_COMMANDES V
        WHERE V.ID_CLIENT = P_ID_CLIENT
          AND (
              P_DATE IS NULL
              OR V.DATE_CREATION >= P_DATE
          )
        ORDER BY V.DATE_CREATION DESC;
END;
/

-- requete pour verifier tous les procédure créer
SELECT
    OBJECT_NAME,
    STATUS
FROM USER_OBJECTS
WHERE OBJECT_TYPE = 'PROCEDURE'
ORDER BY OBJECT_NAME;

-- commande pour inserer les données
BEGIN
    CLIENTS_INSERT(
        P_PRENOM => 'Awa',
        P_NOM => 'Diallo',
        P_ADRESSE => '123 Rue Saint-Denis',
        P_VILLE => 'Montreal',
        P_PROVINCE => 'Quebec',
        P_CODE_POSTAL => 'H2X 3K4',
        P_UTILISATEUR => 'awa_test',
        P_MOT_DE_PASSE => 'Test123',
        P_PHOTO => NULL
    );

    CLIENTS_INSERT(
        P_PRENOM => 'Moussa',
        P_NOM => 'Fall',
        P_ADRESSE => '456 Rue Sherbrooke',
        P_VILLE => 'Montreal',
        P_PROVINCE => 'Quebec',
        P_CODE_POSTAL => 'H2L 1K6',
        P_UTILISATEUR => 'moussa_test',
        P_MOT_DE_PASSE => 'Test456',
        P_PHOTO => NULL
    );

    CLIENTS_INSERT(
        P_PRENOM => 'Sarah',
        P_NOM => 'Martin',
        P_ADRESSE => '789 Rue Ontario',
        P_VILLE => 'Laval',
        P_PROVINCE => 'Quebec',
        P_CODE_POSTAL => 'H7N 2T5',
        P_UTILISATEUR => 'sarah_test',
        P_MOT_DE_PASSE => 'Test789',
        P_PHOTO => NULL
    );
END;
/

COMMIT;

--requete pour verifier si les données sont enregistrer
SELECT
    RAWTOHEX(ID_CLIENT) AS ID_CLIENT,
    PRENOM,
    NOM,
    UTILISATEUR
FROM CLIENTS;

--requete pour inserer des données dans la table ^produit
BEGIN
    PRODUITS_INSERT(
        P_CODE_PRODUIT => 'PROD001',
        P_DESCRIPTION => 'Ordinateur portable',
        P_PRIX_VENTE => 899.99,
        P_PRIX_COUTANT => 650.00
    );

    PRODUITS_INSERT(
        P_CODE_PRODUIT => 'PROD002',
        P_DESCRIPTION => 'Clavier mecanique',
        P_PRIX_VENTE => 89.99,
        P_PRIX_COUTANT => 55.00
    );

    PRODUITS_INSERT(
        P_CODE_PRODUIT => 'PROD003',
        P_DESCRIPTION => 'Souris sans fil',
        P_PRIX_VENTE => 49.99,
        P_PRIX_COUTANT => 25.00
    );
END;
/

COMMIT;

--requete pour verifier si les données sont enregistrer
SELECT
    RAWTOHEX(ID_PRODUIT) AS ID_PRODUIT,
    CODE_PRODUIT,
    DESCRIPTION,
    PRIX_VENTE
FROM PRODUITS;

DESC COMMANDES_INSERT;

--requete pour inserer les données de commande
BEGIN
    COMMANDES_INSERT(
        P_ID_CLIENT => HEXTORAW('0EEC4E9DFC724D51B1CBE4E2A240EFF6'),
        P_ID_PRODUIT => HEXTORAW('073EA90D74784AA2AB97C449A78B1BBF'),
        P_QUANTITE => 1,
        P_PRIX_VENTE => 899.99,
        P_COMMENTAIRES => 'Commande ordinateur portable'
    );

    COMMANDES_INSERT(
        P_ID_CLIENT => HEXTORAW('95487C0911A4475B98F2C07C113993BD'),
        P_ID_PRODUIT => HEXTORAW('449AB0AAEC1043A48363B8B1244A0A5D'),
        P_QUANTITE => 2,
        P_PRIX_VENTE => 89.99,
        P_COMMENTAIRES => 'Commande clavier mecanique'
    );

    COMMANDES_INSERT(
        P_ID_CLIENT => HEXTORAW('CD4E6CF100494C7DB631DE4608DBA539'),
        P_ID_PRODUIT => HEXTORAW('6963225B575B4628882B7D8A77A2CB3F'),
        P_QUANTITE => 3,
        P_PRIX_VENTE => 49.99,
        P_COMMENTAIRES => 'Commande souris sans fil'
    );
END;
/

COMMIT;

--requete pour verifier les données de commande
SELECT *
FROM V_DTX_COMMANDES;


--1- fonction clients_select_all
CREATE OR REPLACE FUNCTION CLIENTS_SELECT_ALL
RETURN SYS_REFCURSOR
AS
    -- Historique de révision
    -- DEVELOPEUR/EUSE                 DATE        MESSAGE
    -- Mamadou Lamine Thiam (2521974)  2026-12-03  Conversion en fonction.
    
    P_RESULTAT SYS_REFCURSOR;
BEGIN
    -- Retourner tous les clients triés par nom et prénom.
    OPEN P_RESULTAT FOR
        SELECT *
        FROM CLIENTS
        ORDER BY NOM, PRENOM;

    RETURN P_RESULTAT;
END;
/



--2- fonction client select one
CREATE OR REPLACE FUNCTION CLIENTS_SELECT_ONE (
    P_ID_CLIENT IN RAW
)
RETURN SYS_REFCURSOR
AS
    -- Historique de révision
    -- DEVELOPEUR/EUSE                 DATE        MESSAGE
    -- Mamadou Lamine Thiam (2521974)  2026-12-03  Conversion en fonction.

    P_RESULTAT SYS_REFCURSOR;
BEGIN
    -- Retourner le client correspondant à son identifiant.
    OPEN P_RESULTAT FOR
        SELECT *
        FROM CLIENTS
        WHERE ID_CLIENT = P_ID_CLIENT;

    RETURN P_RESULTAT;
END;
/

--3-fonction produit select all
CREATE OR REPLACE FUNCTION PRODUITS_SELECT_ALL
RETURN SYS_REFCURSOR
AS
    -- Historique de révision
    -- DEVELOPEUR/EUSE                 DATE        MESSAGE
    -- Mamadou Lamine Thiam (2521974)  2026-12-03  Conversion en fonction.

    P_RESULTAT SYS_REFCURSOR;
BEGIN
    -- Retourner tous les produits triés par code.
    OPEN P_RESULTAT FOR
        SELECT *
        FROM PRODUITS
        ORDER BY CODE_PRODUIT;

    RETURN P_RESULTAT;
END;
/

--4- fonction produit select one
CREATE OR REPLACE FUNCTION PRODUITS_SELECT_ONE (
    P_ID_PRODUIT IN PRODUITS.ID_PRODUIT%TYPE
)
RETURN SYS_REFCURSOR
AS
    -- Historique de révision
    -- DEVELOPEUR/EUSE                 DATE        MESSAGE
    -- Mamadou Lamine Thiam (2521974)  2026-12-03  Conversion en fonction.

    P_RESULTAT SYS_REFCURSOR;
BEGIN
    -- Retourner le produit correspondant à son identifiant.
    OPEN P_RESULTAT FOR
        SELECT *
        FROM PRODUITS
        WHERE ID_PRODUIT = P_ID_PRODUIT;

    RETURN P_RESULTAT;
END;
/

--5- fonction commande select all
CREATE OR REPLACE FUNCTION COMMANDES_SELECT_ALL
RETURN SYS_REFCURSOR
AS
    -- Historique de révision
    -- DEVELOPEUR/EUSE                 DATE        MESSAGE
    -- Mamadou Lamine Thiam (2521974)  2026-12-03  Conversion en fonction.

    P_RESULTAT SYS_REFCURSOR;
BEGIN
    -- Retourner toutes les commandes de la plus récente à la plus ancienne.
    OPEN P_RESULTAT FOR
        SELECT *
        FROM COMMANDES
        ORDER BY DATE_CREATION DESC;

    RETURN P_RESULTAT;
END;
/

--6- fonction commande select one
CREATE OR REPLACE FUNCTION COMMANDES_SELECT_ONE (
    P_ID_COMMANDE IN COMMANDES.ID_COMMANDE%TYPE
)
RETURN SYS_REFCURSOR
AS
    -- Historique de révision
    -- DEVELOPEUR/EUSE                 DATE        MESSAGE
    -- Mamadou Lamine Thiam (2521974)  2026-12-03  Conversion en fonction.

    P_RESULTAT SYS_REFCURSOR;
BEGIN
    -- Retourner la commande correspondant à son identifiant.
    OPEN P_RESULTAT FOR
        SELECT *
        FROM COMMANDES
        WHERE ID_COMMANDE = P_ID_COMMANDE;

    RETURN P_RESULTAT;
END;
/

//modification de la vue 
CREATE OR REPLACE VIEW V_DTX_COMMANDES AS
SELECT
    C.ID_COMMANDE,
    C.ID_CLIENT,
    CL.PRENOM,
    CL.NOM,
    CL.VILLE,
    C.ID_PRODUIT,
    P.CODE_PRODUIT,
    P.DESCRIPTION,
    P.PRIX_VENTE AS PRIX_VENTE_PRODUIT,
    C.QUANTITE,
    C.PRIX_VENTE AS PRIX_VENTE_COMMANDE,
    C.COMMENTAIRES,
    C.DATE_CREATION,
    C.DATE_MODIFICATION,
    C.SOUS_TOTAL,
    C.MONTANT_TAXES,
    C.TOTAL
FROM COMMANDES C
INNER JOIN CLIENTS CL
    ON C.ID_CLIENT = CL.ID_CLIENT
INNER JOIN PRODUITS P
    ON C.ID_PRODUIT = P.ID_PRODUIT;
    



//Ajouter les colonnes financières
ALTER TABLE COMMANDES ADD (
    SOUS_TOTAL NUMBER(9,2),
    MONTANT_TAXES NUMBER(9,2),
    TOTAL NUMBER(9,2)
);
//Vérifier leur présence
SELECT COLUMN_NAME, DATA_TYPE, DATA_PRECISION, DATA_SCALE
FROM USER_TAB_COLUMNS
WHERE TABLE_NAME = 'COMMANDES'
ORDER BY COLUMN_ID;


CREATE OR REPLACE PROCEDURE COMMANDES_INSERT (
    P_ID_CLIENT    IN COMMANDES.ID_CLIENT%TYPE,
    P_ID_PRODUIT   IN COMMANDES.ID_PRODUIT%TYPE,
    P_QUANTITE     IN COMMANDES.QUANTITE%TYPE,
    P_PRIX_VENTE   IN COMMANDES.PRIX_VENTE%TYPE,
    P_COMMENTAIRES IN COMMANDES.COMMENTAIRES%TYPE,
    P_ECOFRAIS     IN COMMANDES.ECOFRAIS%TYPE
)
AS
    -- Historique de révision
    -- DEVELOPEUR/EUSE                 DATE        MESSAGE
    -- Mamadou Lamine Thiam (2521974)  2026-12-07  Ajout du calcul des montants financiers.

    V_SOUS_TOTAL    NUMBER(9,2);
    V_MONTANT_TAXES NUMBER(9,2);
    V_TOTAL         NUMBER(9,2);

BEGIN
    V_SOUS_TOTAL := ROUND(P_PRIX_VENTE * P_QUANTITE, 2);

    V_MONTANT_TAXES := ROUND(V_SOUS_TOTAL * 0.137, 2);

    V_TOTAL := ROUND(V_SOUS_TOTAL + V_MONTANT_TAXES, 2);

    INSERT INTO COMMANDES (
        ID_CLIENT,
        ID_PRODUIT,
        QUANTITE,
        PRIX_VENTE,
        COMMENTAIRES,
        ECOFRAIS,
        SOUS_TOTAL,
        MONTANT_TAXES,
        TOTAL
    )
    VALUES (
        P_ID_CLIENT,
        P_ID_PRODUIT,
        P_QUANTITE,
        P_PRIX_VENTE,
        P_COMMENTAIRES,
        P_ECOFRAIS,
        V_SOUS_TOTAL,
        V_MONTANT_TAXES,
        V_TOTAL
    );
END;
/

//nouvelle version de COMMANDES_UPDATE
CREATE OR REPLACE PROCEDURE COMMANDES_UPDATE (
    P_ID_COMMANDE  IN COMMANDES.ID_COMMANDE%TYPE,
    P_ID_CLIENT    IN COMMANDES.ID_CLIENT%TYPE,
    P_ID_PRODUIT   IN COMMANDES.ID_PRODUIT%TYPE,
    P_QUANTITE     IN COMMANDES.QUANTITE%TYPE,
    P_PRIX_VENTE   IN COMMANDES.PRIX_VENTE%TYPE,
    P_COMMENTAIRES IN COMMANDES.COMMENTAIRES%TYPE,
    P_ECOFRAIS     IN COMMANDES.ECOFRAIS%TYPE
)
AS
    -- Historique de révision
    -- DEVELOPEUR/EUSE                 DATE        MESSAGE
    -- Mamadou Lamine Thiam (2521974)  2026-12-03  Création de COMMANDES_UPDATE.
    -- Mamadou Lamine Thiam (2521974)  2026-12-07  Ajout du calcul des montants financiers.

    V_SOUS_TOTAL    NUMBER(9,2);
    V_MONTANT_TAXES NUMBER(9,2);
    V_TOTAL         NUMBER(9,2);

BEGIN
    V_SOUS_TOTAL := ROUND(P_PRIX_VENTE * P_QUANTITE, 2);

    V_MONTANT_TAXES := ROUND(V_SOUS_TOTAL * 0.137, 2);

    V_TOTAL := ROUND(V_SOUS_TOTAL + V_MONTANT_TAXES, 2);

    UPDATE COMMANDES
    SET
        ID_CLIENT = P_ID_CLIENT,
        ID_PRODUIT = P_ID_PRODUIT,
        QUANTITE = P_QUANTITE,
        PRIX_VENTE = P_PRIX_VENTE,
        COMMENTAIRES = P_COMMENTAIRES,
        ECOFRAIS = P_ECOFRAIS,
        SOUS_TOTAL = V_SOUS_TOTAL,
        MONTANT_TAXES = V_MONTANT_TAXES,
        TOTAL = V_TOTAL,
        DATE_MODIFICATION = SYSTIMESTAMP
    WHERE ID_COMMANDE = P_ID_COMMANDE;
END;
/

CREATE OR REPLACE VIEW V_DTX_COMMANDES AS
SELECT
    C.ID_COMMANDE,
    C.ID_CLIENT,
    CL.PRENOM,
    CL.NOM,
    CL.VILLE,
    C.ID_PRODUIT,
    P.CODE_PRODUIT,
    P.DESCRIPTION,
    P.PRIX_VENTE AS PRIX_VENTE_PRODUIT,
    C.QUANTITE,
    C.PRIX_VENTE AS PRIX_VENTE_COMMANDE,
    C.COMMENTAIRES,
    C.ECOFRAIS,
    C.UTC_DRIFT,
    C.DATE_CREATION,
    C.DATE_MODIFICATION,
    C.SOUS_TOTAL,
    C.MONTANT_TAXES,
    C.TOTAL
FROM COMMANDES C
INNER JOIN CLIENTS CL
    ON C.ID_CLIENT = CL.ID_CLIENT
INNER JOIN PRODUITS P
    ON C.ID_PRODUIT = P.ID_PRODUIT;


SELECT DBMS_METADATA.GET_DDL(
    'PROCEDURE',
    'CLIENTS_INSERT',
    USER
)
FROM DUAL;

//verifaction du nouveau utilisateur
SELECT PRENOM, NOM, UTILISATEUR
FROM CLIENTS
WHERE UTILISATEUR = 'momo';

//verifications si le password est bien crypté
SELECT UTILISATEUR, MOT_DE_PASSE
FROM CLIENTS
WHERE UTILISATEUR = 'momo';

SELECT OBJECT_NAME, OBJECT_TYPE, STATUS
FROM USER_OBJECTS
WHERE OBJECT_NAME = 'CONNEXION';

SHOW USER;
DESC CLIENTS;

//procédure récupère l'empreinte PBKDF2 enregistrée pour l'utilisateur momo
CREATE OR REPLACE PROCEDURE CONNEXION (
    p_utilisateur IN VARCHAR2,
    p_mot_de_passe OUT VARCHAR2
)
AS
BEGIN
    SELECT
        CASE
            WHEN MOT_DE_PASSE = 'encryption'
            THEN 'securityCryptedOn'
            ELSE MOT_DE_PASSE
        END
    INTO p_mot_de_passe
    FROM CLIENTS
    WHERE UTILISATEUR = p_utilisateur;

EXCEPTION
    WHEN NO_DATA_FOUND THEN
        p_mot_de_passe := NULL;
END;
/

//verifcation si la connexion retourne bien le mot de passe enregistré pour l’utilisateur momo
SET SERVEROUTPUT ON;

DECLARE
    v_mot_de_passe VARCHAR2(255);
BEGIN
    CONNEXION('momo', v_mot_de_passe);
    DBMS_OUTPUT.PUT_LINE(v_mot_de_passe);
END;
/


CREATE OR REPLACE PROCEDURE COMMANDES_UPDATE (
    P_ID_COMMANDE  IN COMMANDES.ID_COMMANDE%TYPE,
    P_ID_CLIENT    IN COMMANDES.ID_CLIENT%TYPE,
    P_ID_PRODUIT   IN COMMANDES.ID_PRODUIT%TYPE,
    P_QUANTITE     IN COMMANDES.QUANTITE%TYPE,
    P_PRIX_VENTE   IN COMMANDES.PRIX_VENTE%TYPE,
    P_COMMENTAIRES IN COMMANDES.COMMENTAIRES%TYPE
)
AS
    -- Historique de révision
    -- DEVELOPEUR/EUSE                 DATE        MESSAGE
    -- Mamadou Lamine Thiam (2521974)  2026-12-03  Création de COMMANDES_UPDATE.
    -- Mamadou Lamine Thiam (2521974)  2026-12-07  Suppression de ECOFRAIS.

    V_SOUS_TOTAL    NUMBER(9,2);
    V_MONTANT_TAXES NUMBER(9,2);
    V_TOTAL         NUMBER(9,2);

BEGIN
    V_SOUS_TOTAL := ROUND(P_PRIX_VENTE * P_QUANTITE, 2);

    V_MONTANT_TAXES := ROUND(V_SOUS_TOTAL * 0.137, 2);

    V_TOTAL := ROUND(V_SOUS_TOTAL + V_MONTANT_TAXES, 2);

    UPDATE COMMANDES
    SET
        ID_CLIENT = P_ID_CLIENT,
        ID_PRODUIT = P_ID_PRODUIT,
        QUANTITE = P_QUANTITE,
        PRIX_VENTE = P_PRIX_VENTE,
        COMMENTAIRES = P_COMMENTAIRES,
        SOUS_TOTAL = V_SOUS_TOTAL,
        MONTANT_TAXES = V_MONTANT_TAXES,
        TOTAL = V_TOTAL,
        DATE_MODIFICATION = SYSTIMESTAMP
    WHERE ID_COMMANDE = P_ID_COMMANDE;
END;
/

SHOW ERRORS PROCEDURE COMMANDES_RECHERCHE;

SELECT TEXT
FROM USER_SOURCE
WHERE NAME = 'PRODUITS_SELECT_ONE'
AND TYPE = 'FUNCTION'
ORDER BY LINE;