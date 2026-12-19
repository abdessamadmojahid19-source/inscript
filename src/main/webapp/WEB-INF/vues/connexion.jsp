<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ include file="entete.jspf" %>

<h2>Connexion</h2>
<c:if test="${not empty requestScope.erreur}">
    <p class="erreur"><c:out value="${requestScope.erreur}" /></p>
</c:if>
<form method="post" action="${pageContext.request.contextPath}/connexion">
    <p><label>Identifiant / CNE <input type="text" name="identifiant" autocomplete="username" required></label></p>
    <p><label>Mot de passe <input type="password" name="motDePasse" autocomplete="current-password" required></label></p>
    <button type="submit">Se connecter</button>
</form>
<p>Test étudiant : <code>D130000101</code> / <code>salma2026</code></p>
<p>Test administrateur : <code>admin</code> / <code>admin2026</code></p>

<%@ include file="pied.jspf" %>
