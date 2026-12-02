<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ include file="entete.jspf" %>

<form action="<c:url value='/admin/modules/nouveau'/>" method="post">
    <p>Code <input name="code" value="<c:out value='${param.code}'/>">
        <span style="color:red"><c:out value="${erreurs.code}"/></span></p>
    <p>Intitulé <input name="intitule" value="<c:out value='${param.intitule}'/>">
        <span style="color:red"><c:out value="${erreurs.intitule}"/></span></p>
    <p>Filière <input name="filiere" value="<c:out value='${param.filiere}'/>">
        <span style="color:red"><c:out value="${erreurs.filiere}"/></span></p>
    <p>Semestre <input name="semestre" value="<c:out value='${param.semestre}'/>">
        <span style="color:red"><c:out value="${erreurs.semestre}"/></span></p>
    <p>Places <input name="places" value="<c:out value='${param.places}'/>">
        <span style="color:red"><c:out value="${erreurs.places}"/></span></p>
    <button>Créer</button>
</form>

<%@ include file="pied.jspf" %>