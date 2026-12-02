<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ include file="entete.jspf" %>

<ul>
    <li>Intitulé : <c:out value="${module.intitule}"/></li>
    <li>Filière : <c:out value="${module.filiere}"/></li>
    <li>Semestre : <c:out value="${module.semestre}"/></li>
    <li>Places :
        <c:choose>
            <c:when test="${module.complet}">complet</c:when>
            <c:otherwise><c:out value="${module.places}"/></c:otherwise>
        </c:choose>
    </li>
</ul>

<c:if test="${sessionScope.role == 'etudiant' and not module.complet}">
    <form action="<c:url value='/etudiant/panier'/>" method="post">
        <input type="hidden" name="action" value="ajouter">
        <input type="hidden" name="code" value="<c:out value='${module.code}'/>">
        <button>Ajouter à mon panier</button>
    </form>
</c:if>

<p><a href="<c:url value='/modules'/>">Retour au catalogue</a></p>

<%@ include file="pied.jspf" %>