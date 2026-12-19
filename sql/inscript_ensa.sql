-- À exécuter avec un compte MySQL autorisé à créer une base et un utilisateur.
CREATE DATABASE IF NOT EXISTS inscript_ensa
    CHARACTER SET utf8mb4
    COLLATE utf8mb4_unicode_ci;

CREATE USER IF NOT EXISTS 'inscript'@'localhost' IDENTIFIED BY 'inscript2026';
GRANT ALL PRIVILEGES ON inscript_ensa.* TO 'inscript'@'localhost';

USE inscript_ensa;

CREATE TABLE IF NOT EXISTS module (
    code CHAR(4) NOT NULL,
    intitule VARCHAR(160) NOT NULL,
    filiere VARCHAR(2) NOT NULL,
    semestre INT NOT NULL,
    places INT NOT NULL,
    PRIMARY KEY (code),
    CONSTRAINT chk_module_filiere CHECK (filiere IN ('GI', 'GM')),
    CONSTRAINT chk_module_semestre CHECK (semestre BETWEEN 1 AND 10),
    CONSTRAINT chk_module_places CHECK (places >= 0)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;
