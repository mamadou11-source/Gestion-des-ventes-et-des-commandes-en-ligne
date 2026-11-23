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
-- 2. CREATION DE LA TABLE CLIENTS ET CONTRAINTE
-- =====================================================

CREATE TABLE CLIENTS (

    ID_CLIENT RAW(16) DEFAULT SYS_GUID(),

    PRENOM VARCHAR2(20)
        CONSTRAINT NN_DTX_CLIENTS_PRENOM NOT NULL,

    NOM VARCHAR2(20)
        CONSTRAINT NN_DTX_CLIENTS_NOM NOT NULL,

    ADRESSE VARCHAR2(25)
        CONSTRAINT NN_DTX_CLIENTS_ADRESSE NOT NULL,

    VILLE VARCHAR2(25)
        CONSTRAINT NN_DTX_CLIENTS_VILLE NOT NULL,

    PROVINCE VARCHAR2(25)
        CONSTRAINT NN_DTX_CLIENTS_PROVINCE NOT NULL,

    CODE_POSTAL VARCHAR2(7)
        CONSTRAINT NN_DTX_CLIENTS_CODE_POSTAL NOT NULL,

    UTILISATEUR VARCHAR2(15)
        CONSTRAINT NN_DTX_CLIENTS_UTILISATEUR NOT NULL,

    MOT_DE_PASSE VARCHAR2(255)
        CONSTRAINT NN_DTX_CLIENTS_MOT_DE_PASSE NOT NULL,

    PHOTO BLOB,

    NATIONALITE VARCHAR2(50),

    POIDS NUMBER(5,2),

    TEMPERATURE NUMBER(4,2),

    UTC_DRIFT TIMESTAMP DEFAULT
        (SYS_EXTRACT_UTC(SYSTIMESTAMP) + INTERVAL '1' MONTH)
        CONSTRAINT NN_DTX_CLIENTS_UTC_DRIFT NOT NULL,

    DATE_CREATION TIMESTAMP DEFAULT SYSTIMESTAMP
        CONSTRAINT NN_DTX_CLIENTS_DATE_CREATION NOT NULL,

    DATE_MODIFICATION TIMESTAMP DEFAULT SYSTIMESTAMP
        CONSTRAINT NN_DTX_CLIENTS_DATE_MODIFICATION NOT NULL,

    CONSTRAINT PK_DTX_CLIENTS
        PRIMARY KEY (ID_CLIENT),

    CONSTRAINT UK_DTX_CLIENTS_UTILISATEUR
        UNIQUE (UTILISATEUR)
);


-- =====================================================
-- 3. VERIFICATION DE LA TABLE
-- =====================================================

DESC CLIENTS;


-- =====================================================
-- 4. VERIFICATION DES CONTRAINTES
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