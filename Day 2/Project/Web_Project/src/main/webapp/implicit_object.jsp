
<%@ page language="java"
    contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" %>

<!DOCTYPE html>
<html>
<head>
    <title>Session ID Demonstration</title>
</head>
<body>

    <%
        String sessionId = session.getId();
    out.println("h2>Session ID is "+ sessionId +"</h2>");
    Object slogan=application.getAttribute("slogan");
    String ClassName =page.getClass().getName();
    %>

    <h2>Session ID = <%= sessionId %></h2>
      <h2>Our Slogan=<%=slogan %></h2>
      <h2>Class Name=<%=ClassName %></h2>

</body>
</html>
