<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
<head><title>Nuevo Paciente</title></head>
<body>
  <h1>Registrar Paciente</h1>
  <form action="${pageContext.request.contextPath}/patients" method="post">
    <label>Documento</label><br/>
    <input type="text" name="document" required><br/>
    <label>Nombre completo</label><br/>
    <input type="text" name="fullName" required><br/>
    <label>Teléfono</label><br/>
    <input type="text" name="phone"><br/>
    <label>Email</label><br/>
    <input type="email" name="email"><br/><br/>
    <button type="submit">Guardar</button>
  </form>
  <p><a href="${pageContext.request.contextPath}/patients">Ver lista (GET)</a></p>
</body>
</html>
