<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ include file="entete.jspf" %>

<c:choose>
    <c:when test="${not empty requestScope.module}">
        <h2>Inscrits au module <c:out value="${requestScope.module.code}" /></h2>
        <p><a href="${pageContext.request.contextPath}/admin/inscrits">← Retour aux modules</a></p>
        <p><strong><c:out value="${requestScope.module.intitule}" /></strong> —
            <c:out value="${requestScope.module.filiere}" />, semestre <c:out value="${requestScope.module.semestre}" /></p>
        <p>Nombre d'inscrits : <c:out value="${requestScope.nombreInscrits}" /> ·
            Places restantes : <c:out value="${requestScope.module.places}" /></p>
        <c:choose>
            <c:when test="${empty requestScope.inscrits}"><p>Aucun étudiant n'est inscrit à ce module.</p></c:when>
            <c:otherwise>
                <table>
                    <thead><tr><th>CNE</th><th>Nom</th><th>Prénom</th><th>Filière</th></tr></thead>
                    <tbody><c:forEach var="etudiant" items="${requestScope.inscrits}">
                        <tr><td><c:out value="${etudiant.cne}" /></td><td><c:out value="${etudiant.nom}" /></td>
                            <td><c:out value="${etudiant.prenom}" /></td><td><c:out value="${etudiant.filiere}" /></td></tr>
                    </c:forEach></tbody>
                </table>
            </c:otherwise>
        </c:choose>
    </c:when>
    <c:otherwise>
        <h2>Administration des inscriptions</h2>
        <c:if test="${not empty requestScope.flash}">
            <p><c:out value="${requestScope.flash}" /></p>
        </c:if>
        <p>État du site : <strong><c:choose><c:when test="${requestScope.maintenance}">MAINTENANCE</c:when><c:otherwise>EN LIGNE</c:otherwise></c:choose></strong></p>
        <form method="post" action="${pageContext.request.contextPath}/admin/maintenance">
            <button type="submit"><c:choose><c:when test="${requestScope.maintenance}">Désactiver la maintenance</c:when><c:otherwise>Activer la maintenance</c:otherwise></c:choose></button>
        </form>
        <p><a href="${pageContext.request.contextPath}/admin/modules/nouveau">Créer un module</a></p>
        <table>
            <thead><tr><th>Code</th><th>Intitulé</th><th>Inscrits</th><th>Places restantes</th><th>Action</th></tr></thead>
            <tbody><c:forEach var="module" items="${requestScope.modules}">
                <c:url var="inscritsUrl" value="/admin/inscrits"><c:param name="code" value="${module.code}" /></c:url>
                <tr><td><a href="${inscritsUrl}"><c:out value="${module.code}" /></a></td>
                    <td><c:out value="${module.intitule}" /></td>
                    <td><c:out value="${requestScope.nombresInscrits[module.code]}" /></td>
                    <td><c:out value="${module.places}" /></td>
                    <td>
                        <form method="post" action="${pageContext.request.contextPath}/admin/modules/supprimer">
                            <input type="hidden" name="code" value="${module.code}">
                            <button type="submit">Supprimer</button>
                        </form>
                    </td></tr>
            </c:forEach></tbody>
        </table>
    </c:otherwise>
</c:choose>

<%@ include file="pied.jspf" %>
