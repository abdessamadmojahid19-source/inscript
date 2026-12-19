<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ include file="entete.jspf" %>

<h2>Catalogue des modules</h2>
<c:if test="${not empty requestScope.message}">
    <p class="erreur"><c:out value="${requestScope.message}" /></p>
</c:if>

<p>Choisissez une filière :</p>
<p>
    <a href="${pageContext.request.contextPath}/modules?filiere=toutes">Toutes les filières</a> ·
    <a href="${pageContext.request.contextPath}/modules?filiere=GI">GI</a> ·
    <a href="${pageContext.request.contextPath}/modules?filiere=GM">GM</a>
</p>
<p>Filtre actif : <strong><c:out value="${requestScope.filiereActive}" /></strong></p>

<c:choose>
    <c:when test="${empty requestScope.modules}">
        <p>Aucun module à afficher.</p>
    </c:when>
    <c:otherwise>
        <table>
            <thead><tr><th>Code</th><th>Intitulé</th><th>Filière</th><th>Semestre</th><th>Places</th></tr></thead>
            <tbody>
            <c:forEach var="module" items="${requestScope.modules}">
                <c:url var="moduleUrl" value="/modules/${module.code}" />
                <tr>
                    <td><a href="${moduleUrl}"><c:out value="${module.code}" /></a></td>
                    <td><c:out value="${module.intitule}" /></td>
                    <td><c:out value="${module.filiere}" /></td>
                    <td><c:out value="${module.semestre}" /></td>
                    <td><c:choose><c:when test="${module.complet}">complet</c:when><c:otherwise><c:out value="${module.places}" /></c:otherwise></c:choose></td>
                </tr>
            </c:forEach>
            </tbody>
        </table>
    </c:otherwise>
</c:choose>

<%@ include file="pied.jspf" %>
