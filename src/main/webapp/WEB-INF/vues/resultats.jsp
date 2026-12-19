<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ include file="entete.jspf" %>

<h2>Résultats de recherche</h2>
<p><c:out value="${requestScope.nombreResultats}" /> module(s) trouvé(s) pour « <c:out value="${requestScope.recherche}" /> ».</p>
<ul>
    <c:forEach var="module" items="${requestScope.resultats}">
        <c:url var="moduleUrl" value="/modules/${module.code}" />
        <li><a href="${moduleUrl}"><c:out value="${module.code}" /> — <c:out value="${module.intitule}" /></a></li>
    </c:forEach>
</ul>

<%@ include file="pied.jspf" %>
