<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ include file="entete.jspf" %>

<c:choose>
    <c:when test="${empty modules}"><p>Votre panier est vide.</p></c:when>
    <c:otherwise>
        <table border="1" cellpadding="4">
            <c:forEach var="m" items="${modules}">
                <tr>
                    <td><c:out value="${m.code}"/></td>
                    <td><c:out value="${m.intitule}"/></td>
                    <td>
                        <form action="<c:url value='/etudiant/panier'/>" method="post">
                            <input type="hidden" name="action" value="retirer">
                            <input type="hidden" name="code" value="<c:out value='${m.code}'/>">
                            <button>Retirer</button>
                        </form>
                    </td>
                </tr>
            </c:forEach>
        </table>
        <form action="<c:url value='/etudiant/panier'/>" method="post">
            <input type="hidden" name="action" value="valider">
            <button>Valider</button>
        </form>
    </c:otherwise>
</c:choose>

<%@ include file="pied.jspf" %>