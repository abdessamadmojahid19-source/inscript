<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ include file="entete.jspf" %>

<c:if test="${not empty erreur}"><p style="color:red"><c:out value="${erreur}"/></p></c:if>

<form action="<c:url value='/connexion'/>" method="post">
    <p><label>Identifiant <input name="identifiant"></label></p>
    <p><label>Mot de passe <input type="password" name="motDePasse"></label></p>
    <button>Se connecter</button>
</form>

<%@ include file="pied.jspf" %>