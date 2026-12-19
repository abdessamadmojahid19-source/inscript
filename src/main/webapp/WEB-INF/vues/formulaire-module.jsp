<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fn" uri="jakarta.tags.functions" %>
<%@ include file="entete.jspf" %>

<h2>Créer un nouveau module</h2>
<c:if test="${not empty requestScope.erreurs}">
    <p class="erreur">Corrigez les champs signalés.</p>
</c:if>
<form method="post" action="${pageContext.request.contextPath}/admin/modules/nouveau">
    <p><label>Code
        <input type="text" name="code" value="${fn:escapeXml(requestScope.valeurs.code)}" placeholder="M299" required>
    </label></p>
    <c:if test="${not empty requestScope.erreurs.code}"><p class="erreur"><c:out value="${requestScope.erreurs.code}" /></p></c:if>

    <p><label>Intitulé
        <input type="text" name="intitule" value="${fn:escapeXml(requestScope.valeurs.intitule)}" placeholder="Intitulé du module" required>
    </label></p>
    <c:if test="${not empty requestScope.erreurs.intitule}"><p class="erreur"><c:out value="${requestScope.erreurs.intitule}" /></p></c:if>

    <p><label>Filière
        <select name="filiere" required>
            <option value="">Choisir</option>
            <option value="GI" ${requestScope.valeurs.filiere == 'GI' ? 'selected' : ''}>GI</option>
            <option value="GM" ${requestScope.valeurs.filiere == 'GM' ? 'selected' : ''}>GM</option>
        </select>
    </label></p>
    <c:if test="${not empty requestScope.erreurs.filiere}"><p class="erreur"><c:out value="${requestScope.erreurs.filiere}" /></p></c:if>

    <p><label>Semestre
        <input type="number" name="semestre" min="1" max="10" value="${fn:escapeXml(requestScope.valeurs.semestre)}" required>
    </label></p>
    <c:if test="${not empty requestScope.erreurs.semestre}"><p class="erreur"><c:out value="${requestScope.erreurs.semestre}" /></p></c:if>

    <p><label>Places
        <input type="number" name="places" min="0" value="${fn:escapeXml(requestScope.valeurs.places)}" required>
    </label></p>
    <c:if test="${not empty requestScope.erreurs.places}"><p class="erreur"><c:out value="${requestScope.erreurs.places}" /></p></c:if>
    <button type="submit">Créer le module</button>
</form>

<%@ include file="pied.jspf" %>
