-- =====================================================
-- PROJET 420-PA3-AS
-- BASE DE DONNEES ORACLE
-- =====================================================
-- Developpeur : [MAMADOU LAMINE THIAM]
-- Numero etudiant : [2521974]
-- Date : 2026-11-23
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

//J'ai creer mes deux index COMMANDE_INDEX_CLIENT et COMMANDE_INDEX_PRODUIT