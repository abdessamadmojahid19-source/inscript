<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ include file="entete.jspf" %>

<h2>Détail du module <c:out value="${requestScope.module.code}" /></h2>
<dl>
    <dt>Code</dt><dd><c:out value="${requestScope.module.code}" /></dd>
    <dt>Intitulé</dt><dd><c:out value="${requestScope.module.intitule}" /></dd>
    <dt>Filière</dt><dd><c:out value="${requestScope.module.filiere}" /></dd>
    <dt>Semestre</dt><dd><c:out value="${requestScope.module.semestre}" /></dd>
    <dt>Places restantes</dt>
    <dd><c:choose><c:when test="${requestScope.module.complet}">complet</c:when><c:otherwise><c:out value="${requestScope.module.places}" /></c:otherwise></c:choose></dd>
</dl>

<c:choose>
    <c:when test="${requestScope.etudiantConnecte and not requestScope.module.complet}">
        <form method="post" action="${pageContext.request.contextPath}/etudiant/panier">
            <input type="hidden" name="action" value="ajouter">
            <input type="hidden" name="code" value="${requestScope.module.code}">
            <button type="submit">Ajouter à mon panier</button>
        </form>
    </c:when>
    <c:when test="${requestScope.etudiantConnecte}">
        <p>Ce module est complet : il ne peut pas être ajouté depuis cette page.</p>
    </c:when>
    <c:otherwise>
        <p><a href="${pageContext.request.contextPath}/connexion">Connectez-vous comme étudiant</a> pour ajouter ce module à votre panier.</p>
    </c:otherwise>
</c:choose>
<p><a href="${pageContext.request.contextPath}/modules">Retour au catalogue</a></p>

<%@ include file="pied.jspf" %>
