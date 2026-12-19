<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ include file="entete.jspf" %>

<h2>Mon panier</h2>
<p>Nombre de modules dans le panier : <c:out value="${requestScope.nombrePanier}" /></p>
<c:choose>
    <c:when test="${empty requestScope.modulesPanier}">
        <p>Votre panier est vide.</p>
        <p><a href="${pageContext.request.contextPath}/modules">Parcourir les modules</a></p>
    </c:when>
    <c:otherwise>
        <table>
            <thead><tr><th>Code</th><th>Module</th><th>Action</th></tr></thead>
            <tbody>
            <c:forEach var="module" items="${requestScope.modulesPanier}">
                <tr>
                    <td><c:out value="${module.code}" /></td>
                    <td><c:out value="${module.intitule}" /></td>
                    <td>
                        <form method="post" action="${pageContext.request.contextPath}/etudiant/panier">
                            <input type="hidden" name="action" value="retirer">
                            <input type="hidden" name="code" value="${module.code}">
                            <button type="submit">Retirer</button>
                        </form>
                    </td>
                </tr>
            </c:forEach>
            </tbody>
        </table>
        <form method="post" action="${pageContext.request.contextPath}/etudiant/panier">
            <input type="hidden" name="action" value="valider">
            <button type="submit">Valider mon panier</button>
        </form>
    </c:otherwise>
</c:choose>

<%@ include file="pied.jspf" %>
