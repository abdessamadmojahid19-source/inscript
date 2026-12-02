<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ include file="entete.jspf" %>

<p>Recherche : <c:out value="${q}"/></p>
<ul>
    <c:forEach var="m" items="${modules}">
        <li><a href="<c:url value='/modules/${m.code}'/>"><c:out value="${m.code}"/></a>
            - <c:out value="${m.intitule}"/></li>
    </c:forEach>
</ul>

<%@ include file="pied.jspf" %>