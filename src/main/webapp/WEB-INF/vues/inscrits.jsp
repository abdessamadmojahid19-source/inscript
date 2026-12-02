<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ include file="entete.jspf" %>

<c:if test="${not empty flash}"><p><strong><c:out value="${flash}"/></strong></p></c:if>

<c:choose>
    <c:when test="${not empty module}">
        <ul>
            <c:forEach var="e" items="${inscrits}">
                <li><c:out value="${e.cne}"/> - <c:out value="${e.prenom}"/> <c:out value="${e.nom}"/></li>
            </c:forEach>
        </ul>
        <p><a href="<c:url value='/admin/inscrits'/>">Retour</a></p>
    </c:when>
    <c:otherwise>
        <p>Maintenance :
            <c:out value="${applicationScope.maintenance == true ? 'activée' : 'désactivée'}"/></p>
        <form action="<c:url value='/admin/maintenance'/>" method="post">
            <button>Activer / désactiver la maintenance</button>
        </form>

        <table border="1" cellpadding="4">
            <tr><th>Code</th><th>Intitulé</th><th>Inscrits</th><th>Places restantes</th><th></th></tr>
            <c:forEach var="m" items="${modules}">
                <tr>
                    <td><c:out value="${m.code}"/></td>
                    <td><c:out value="${m.intitule}"/></td>
                    <td><a href="<c:url value='/admin/inscrits?code=${m.code}'/>"><c:out value="${nbInscrits[m.code]}"/></a></td>
                    <td><c:out value="${m.places}"/></td>
                    <td>
                        <form action="<c:url value='/admin/modules/supprimer'/>" method="post">
                            <input type="hidden" name="code" value="<c:out value='${m.code}'/>">
                            <button>Supprimer</button>
                        </form>
                    </td>
                </tr>
            </c:forEach>
        </table>
    </c:otherwise>
</c:choose>

<%@ include file="pied.jspf" %>