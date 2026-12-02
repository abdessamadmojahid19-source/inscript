<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ include file="entete.jspf" %>

<c:if test="${not empty flash}"><p><strong><c:out value="${flash}"/></strong></p></c:if>

<p><c:out value="${etudiant.prenom}"/> <c:out value="${etudiant.nom}"/>
    (<c:out value="${etudiant.cne}"/>, filière <c:out value="${etudiant.filiere}"/>)</p>

<h2>Mes inscriptions</h2>
<c:choose>
    <c:when test="${empty inscriptions}"><p>Aucune inscription.</p></c:when>
    <c:otherwise>
        <ul>
            <c:forEach var="m" items="${inscriptions}">
                <li><c:out value="${m.code}"/> - <c:out value="${m.intitule}"/> (S<c:out value="${m.semestre}"/>)</li>
            </c:forEach>
        </ul>
    </c:otherwise>
</c:choose>

<p>Modules dans le panier : <c:out value="${nbPanier}"/></p>
<p>Étudiants connectés : <c:out value="${connectes}"/></p>
<p>Session : <c:out value="${pageContext.session.id}"/>
    (durée de vie : <c:out value="${pageContext.session.maxInactiveInterval}"/> s)</p>

<%@ include file="pied.jspf" %>