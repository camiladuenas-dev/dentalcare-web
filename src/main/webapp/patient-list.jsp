<%@ taglib prefix="c" uri="http://jakarta.ee/jstl/core" %>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
<head><title>Pacientes</title></head>
<body>
  <h1>Pacientes (GET)</h1>
  <p><a href="${pageContext.request.contextPath}/patients/new">Nuevo paciente</a></p>
  <c:choose>
    <c:when test="${empty patients}">
      <p>No hay pacientes.</p>
    </c:when>
    <c:otherwise>
      <table border="1" cellpadding="6">
        <tr><th>#</th><th>Documento</th><th>Nombre</th><th>Teléfono</th><th>Email</th></tr>
        <c:forEach var="p" items="${patients}" varStatus="st">
          <tr>
            <td>${st.count}</td>
            <td>${p.document}</td>
            <td>${p.fullName}</td>
            <td>${empty p.phone ? '-' : p.phone}</td>
            <td>${empty p.email ? '-' : p.email}</td>
          </tr>
        </c:forEach>
      </table>
    </c:otherwise>
  </c:choose>
</body>
</html>
