<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ include file="entete.jspf" %>

<h2>Mon dossier étudiant</h2>
<c:if test="${not empty requestScope.flash}">
    <p class="succes"><c:out value="${requestScope.flash}" /></p>
</c:if>
<p><strong>Nom :</strong> <c:out value="${requestScope.etudiant.prenom}" /> <c:out value="${requestScope.etudiant.nom}" /></p>
<p><strong>CNE :</strong> <c:out value="${requestScope.etudiant.cne}" /></p>
<p><strong>Filière :</strong> <c:out value="${requestScope.etudiant.filiere}" /></p>
<p><strong>Modules dans le panier :</strong> <c:out value="${requestScope.nombrePanier}" /> —
    <a href="${pageContext.request.contextPath}/etudiant/panier">Ouvrir le panier</a>
</p>
<p><strong>Étudiants actuellement connectés :</strong> <c:out value="${requestScope.connectes}" /></p>
<p><strong>Identifiant de session :</strong> <c:out value="${requestScope.identifiantSession}" /></p>
<p><strong>Durée d'inactivité maximale :</strong> <c:out value="${requestScope.delaiInactivite}" /> secondes</p>

<h3>Mes inscriptions</h3>
<c:choose>
    <c:when test="${empty requestScope.inscriptions}"><p>Aucune inscription pour le moment.</p></c:when>
    <c:otherwise>
        <ul>
            <c:forEach var="inscription" items="${requestScope.inscriptions}">
                <li><c:out value="${inscription.module.code}" /> —
                    <c:out value="${inscription.module.intitule}" />
                    (le <c:out value="${inscription.dateInscription}" />)</li>
            </c:forEach>
        </ul>
    </c:otherwise>
</c:choose>

<h3>S'inscrire à tout un semestre</h3>
<c:forEach var="semestre" items="${requestScope.semestres}">
    <form method="post" action="${pageContext.request.contextPath}/etudiant/semestre">
        <input type="hidden" name="semestre" value="${semestre}">
        <button type="submit">S'inscrire à tout le semestre <c:out value="${semestre}" /></button>
    </form>
</c:forEach>

<%@ include file="pied.jspf" %>