<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>

<h2>
    Xin chào ${sessionScope.loggedUser} - ${sessionScope.role}
</h2>

<table border="1">
    <c:forEach var="o" items="${orders}">
        <tr>
            <td>${o.id}</td>
            <td>${o.name}</td>
            <td><fmt:formatNumber value="${o.price}" type="currency" currencySymbol="₫"/></td>
            <td><fmt:formatDate value="${o.date}" pattern="dd/MM/yyyy"/></td>
        </tr>
    </c:forEach>
</table>

<p>Tổng lượt xem: ${applicationScope.totalViewCount}</p>

<a href="${pageContext.request.contextPath}/logout">Logout</a>