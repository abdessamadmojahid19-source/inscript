# Inscript'ENSA — TP2

Application Jakarta EE de gestion des inscriptions aux modules. Le TP2 utilise MySQL pour le catalogue, un DAO JDBC, des servlets contrôleurs et des vues JSP/JSTL.

## Prérequis

- JDK 17 ou plus récent (`JAVA_HOME` doit pointer vers ce JDK, car le wrapper Maven s'appuie sur cette variable).
- Maven (ou le wrapper `mvnw.cmd`).
- MySQL et Tomcat 11 (l'application utilise Jakarta Servlet 6.1).
- La base et la table `module`, créées avec [`sql/inscript_ensa.sql`](sql/inscript_ensa.sql).

La configuration de connexion se trouve dans `src/main/webapp/WEB-INF/web.xml` (`db.url`, `db.utilisateur`, `db.motDePasse`). Ajustez ces paramètres si les identifiants MySQL locaux diffèrent.

## Construire et déployer

1. Créez la base depuis phpMyAdmin ou exécutez `sql/inscript_ensa.sql` avec un compte MySQL autorisé à créer un utilisateur.
2. Rechargez le projet Maven dans IntelliJ.
3. Construisez le WAR avec `mvnw.cmd clean package`.
4. Déployez `target/inscript.war` sur Tomcat 11 et démarrez le serveur.
5. Ouvrez `http://localhost:8080/inscript/`.

La connexion de démonstration administrateur est `admin` / `admin2026`. Les comptes étudiants de démonstration sont déclarés dans `Donnees.java`.

## Parcours de contrôle du TP2

1. Connectez-vous comme administrateur et créez `M299`, intitulé `Test de charge`, filière `GI`, semestre `3`, places `1`.
2. Vérifiez la ligne `M299` dans phpMyAdmin, redémarrez Tomcat et vérifiez qu'elle est toujours présente au catalogue.
3. Supprimez puis recréez `M299` pour le contrôle de concurrence. Le bouton de suppression refuse un module qui a déjà des inscrits.
4. Avec une place disponible et `delaiVerificationMs` à `200` dans `web.xml`, lancez `ma.ensaf.inscript.outils.Rafale` depuis IntelliJ (argument facultatif : code du module). Trois étudiants valident en même temps : une inscription doit réussir, deux doivent être refusées, et il doit rester zéro place. Remettez la place à 1 et redémarrez Tomcat entre les essais.
5. Lancez `ma.ensaf.inscript.outils.EssaiDao` pour comparer la recherche par `PreparedStatement` à la démonstration vulnérable par concaténation. Cette dernière reste exclusivement dans `outils.EssaiDao` et ne doit jamais être copiée dans l'application.

## Organisation

- `dao/` : accès JDBC aux modules.
- `model/Donnees.java` : coordination des données, DAO et inscriptions en mémoire.
- `web/` : servlets, filtres et listeners.
- `webapp/WEB-INF/vues/` : JSP accessibles par les contrôleurs, avec fragments `.jspf`.
- `outils/` : programmes locaux de démonstration et de concurrence.
