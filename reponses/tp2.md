# Réponses et vérifications — TP2

## Persistance JDBC

Les modules sont chargés et modifiés par `ModuleDaoJdbc`. La création de module appelle `findByCode` pour vérifier l'unicité, puis `save` ; le contrôleur redirige vers `/modules/CODE` après succès. Les paramètres SQL sont liés avec `PreparedStatement`, et les ressources JDBC sont fermées avec `try-with-resources`.

## MVC et JSP

Les servlets préparent les attributs de requête et font un `forward` vers une vue protégée sous `WEB-INF/vues`. Les JSP utilisent JSTL (`c:out`, `c:forEach`, `c:choose`, `c:url`) et incluent l'en-tête et le pied communs.

## Création et suppression

Le formulaire conserve les valeurs saisies en cas d'erreur et affiche les messages associés aux champs. La suppression est envoyée en POST. Si le module a des inscrits, le DAO n'est pas appelé et le message flash indique que la suppression est refusée ; sinon le module est supprimé puis l'administrateur revient à `/admin/inscrits`.

## Concurrence sur la dernière place

Le DAO prend une place avec une instruction atomique `UPDATE ... WHERE places > 0`. Avec trois validations simultanées pour une seule place, le résultat attendu est une inscription acceptée, deux refusées et zéro place restante. Le contrôle réel doit être exécuté avec Tomcat, MySQL et `outils.Rafale` ; noter ici la sortie observée après chaque essai.

## Injection SQL

La valeur d'essai est `GI' OR '1'='1`. La méthode sûre de `ModuleDaoJdbc` la traite comme une valeur littérale et ne doit renvoyer aucun module. La méthode de démonstration dans `outils.EssaiDao` concatène volontairement la chaîne dans SQL et doit renvoyer les lignes de la table. Cette méthode vulnérable reste hors des servlets et du DAO de l'application.

## À valider sur l'installation locale

- Créer `M299` dans le formulaire et confirmer sa persistance après redémarrage de Tomcat.
- Vérifier la suppression d'un module sans inscrit et le refus d'un module avec inscrit.
- Exécuter trois fois le contrôle `Rafale`, en remettant une place disponible et en redémarrant Tomcat entre les essais.
- Lancer `EssaiDao` et consigner les sorties observées dans cette page.
