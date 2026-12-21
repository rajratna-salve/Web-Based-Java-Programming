
<%@ page language="java"
    contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"
    import="java.time.LocalDate,java.time.LocalTime"
%>

<!DOCTYPE html>
<html>

<head>
    <title>JSP Declaration and Expression</title>
</head>

<body>

    <%-- Including the resource => greet.html --%>
    <%@ include file="greet.html" %>

    <%-- Defining a variable and a method --%>
    <%!
        int num = 7;

        String sayWelcome(String name) {
            return "Welcome " + name;
        }
    %>

    <%-- Using the variable and method through expression --%>

    <h2>Num = <%= num %></h2>

    <h2>Square of = <%= num %> is <%= (num * num) %></h2>

    <h2>Is = <%= num %> &lt; 5? <%= (num < 5) %></h2>

    <h2>Reply from method to Raj is <%= sayWelcome("Raj") %></h2>

    <h2>Reply from method to Unknown User is <%= sayWelcome("Guest") %></h2>

    <%-- Printing HELLO 5 times in H1 style --%>

    <%
        for (int a = 1; a <= 5; a++) {
    %>

        <h1>HELLO</h1>

    <%
        }
    %>

    <%-- Showing today's date and current time --%>

    <h2>Today is <%= LocalDate.now() %></h2>

    <h2>Now the time is <%= LocalTime.now() %></h2>

</body>
</html>
